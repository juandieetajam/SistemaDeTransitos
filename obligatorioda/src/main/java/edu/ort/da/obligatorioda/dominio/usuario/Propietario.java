package edu.ort.da.obligatorioda.dominio.usuario;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import edu.ort.da.obligatorioda.Exceptions.PeajeException;
import edu.ort.da.obligatorioda.dominio.bonificacion.BonificacionPuesto;
import edu.ort.da.obligatorioda.dominio.observer.Observable;
import edu.ort.da.obligatorioda.dominio.observer.Observador;
import edu.ort.da.obligatorioda.dominio.observer.ObservadorImpl;
import edu.ort.da.obligatorioda.dominio.puesto.Puesto;
import edu.ort.da.obligatorioda.dominio.vehiculo.Vehiculo;

public class Propietario extends Usuario implements Observable {

	private double saldo;
	private Collection<Vehiculo> vehiculos;
	private Collection<BonificacionPuesto> bonificacionPuestoAsignados;
	private Collection<Notificacion> notificacion;
	private EstadoPropietario estado;
	private double saldoMinimoParaAlerta;
	private ObservadorImpl observador;

	public enum Eventos {
		SALDO_ACTUALIZADO,
		ESTADO_ACTUALIZADO,
		NOTIFICACION_AGREGADA,
		BONIFICACION_ASIGNADA,
		TRANSITO_REALIZADO
	};

	public Propietario(String cedula, String password, String nombreCompleto, double saldo, EstadoPropietario estado) {
		super(cedula, password, nombreCompleto);
		this.saldo = saldo;
		this.vehiculos = new ArrayList<>();
		this.bonificacionPuestoAsignados = new ArrayList<>();
		this.notificacion = new ArrayList<>();
		this.saldoMinimoParaAlerta = 500.0;
		this.observador = new ObservadorImpl();
		this.estado = estado;
	}

	// Getters
	public double getSaldo() {
		return saldo;
	}

	public EstadoPropietario getEstadoPropietario() {
		return estado;
	}

	public List<Vehiculo> getVehiculos() {
		return new ArrayList<>(vehiculos);
	}

	public List<BonificacionPuesto> getBonificacionesAsignadas() {
		return new ArrayList<>(bonificacionPuestoAsignados);
	}

	public List<Notificacion> getNotificaciones() {
		return new ArrayList<>(notificacion);
	}

	public BonificacionPuesto getBonificacionPorPuesto(Puesto puesto) {
		for (BonificacionPuesto b : bonificacionPuestoAsignados) {
			if (b.getPuesto().equals(puesto)) {
				return b;
			}
		}
		return null;
	}

	// Setters

	public void addVehiculo(Vehiculo v) {
		vehiculos.add(v);
	}

	public void setEstadoPropietario(EstadoPropietario es) throws PeajeException {
		if (estado.equals(es)) {
			throw new PeajeException("El propietario ya se encuentra en el estado: " + es.getNombreEstado());
		}
		this.estado = es;
		this.notificacion.add(new Notificacion(fechaComoString()
				+ " Se ha cambiado tu estado en el sistema. Tu estado actual es: " + this.estado.getNombreEstado()));
		observador.avisarEvento(this, Eventos.ESTADO_ACTUALIZADO);
		observador.avisarEvento(this, Eventos.NOTIFICACION_AGREGADA);
	}

	public void addBonificacionPuesto(BonificacionPuesto nueva) throws PeajeException {
		if (!puedeAsignarBonificacion()) {
			throw new PeajeException("El propietario está deshabilitado. No se pueden asignar bonificaciones.");
		}
		if (!yaExisteBonificacionPuesto(nueva)) {
			bonificacionPuestoAsignados.add(nueva);
			observador.avisarEvento(this, Eventos.BONIFICACION_ASIGNADA);
		} else {
			throw new PeajeException("Ya tiene una bonificación asignada para ese puesto");
		}
	}

	private boolean yaExisteBonificacionPuesto(BonificacionPuesto buscada) {
		for (BonificacionPuesto b : bonificacionPuestoAsignados) {
			if (b.equals(buscada)) {
				return true;
			}
		}
		return false;
	}

	public void addNotificacion(Notificacion not) throws PeajeException {
		if (!puedeRegistrarNotificacion()) {
			throw new PeajeException("El propietario no puede registrar notificaciones en este estado.");
		}
		notificacion.add(not);
		observador.avisarEvento(this, Eventos.NOTIFICACION_AGREGADA);
	}

	// Delegación al estado
	public boolean puedeRegistrarNotificacion() {
		return estado.puedeRegistrarNotificacion();
	}

	public boolean puedeIngresarAlSistema() {
		return estado.puedeIngresarAlSistema();
	}

	public boolean puedeRealizarTransito() {
		return estado.puedeRealizarTransito();
	}

	public boolean puedeAplicarBonificacion() {
		return estado.puedeAplicarBonificacion();
	}

	public boolean puedeAsignarBonificacion() {
		return estado.puedeAsignarBonificacion();
	}

	public void borrarNotificaciones() {
		notificacion.clear();
	}

	public boolean esVehiculoDePropietario(Vehiculo vehiculo) {
		return vehiculos.contains(vehiculo);
	}

	// Validaciones para transito
	public boolean tieneSaldoSuficienteParaTransito(double montoTransito) {
		return this.saldo >= montoTransito;
	}

	public void validarPuedeRelizarTransito(double montoTransito) throws PeajeException {
		if (!puedeRealizarTransito()) {
			throw new PeajeException("El propietario del vehículo está "
					+ this.getEstadoPropietario().getNombreEstado() + ", no puede realizar tránsitos");
		}
		if (!tieneSaldoSuficienteParaTransito(montoTransito)) {
			throw new PeajeException("Saldo insuficiente: $ " + this.getSaldo());
		}
	}

	// LOGICA DE CALCULAR SALDO
	private String fechaComoString() {
		DateTimeFormatter formatterFechaNotificacion = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
		return LocalDateTime.now().format(formatterFechaNotificacion);
	}

	public void addNotificacionPorTransito(Puesto puesto, Vehiculo vehiculo) throws PeajeException {
		if (puedeRegistrarNotificacion()) {
			addNotificacion(new Notificacion(fechaComoString() + " Pasaste por el puesto "
					+ puesto.getNombrePuesto() + " con el vehículo " + vehiculo.getMatricula()));
			observador.avisarEvento(this, Eventos.NOTIFICACION_AGREGADA);
		}
	}

	public void addNotificacionTransitoRealizado(String nombrePuesto, String matriculaVehiculo) throws PeajeException {
		if (puedeRegistrarNotificacion()) {
			addNotificacion(new Notificacion(fechaComoString() + " Pasaste por el puesto " + '"' + nombrePuesto + '"'
					+ " con el vehículo " + '"' + matriculaVehiculo + '"'));
			observador.avisarEvento(this, Eventos.NOTIFICACION_AGREGADA);
		}
	}

	public void actualizarSaldo(double montoTransito) {
		saldo = saldo - montoTransito;
		if (saldo < saldoMinimoParaAlerta && puedeRegistrarNotificacion()) {
			Notificacion not = new Notificacion(
					fechaComoString() + " Tu saldo actual es de $ " + getSaldo() + ". Por favor, recargue su cuenta.");
			this.notificacion.add(not);
			observador.avisarEvento(this, Eventos.NOTIFICACION_AGREGADA);
		}
		observador.avisarEvento(this, Eventos.SALDO_ACTUALIZADO);
	}

	@Override
	public void agregar(Observador o) {
		observador.agregar(o);
	}

	@Override
	public void remover(Observador o) {
		observador.remover(o);
	}

	public void seRealizoTransitoCorrectamente() {
		observador.avisarEvento(this, Eventos.TRANSITO_REALIZADO);
	}

}