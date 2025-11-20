package edu.ort.da.obligatorioda.servicio;

import java.util.List;

import edu.ort.da.obligatorioda.dominio.bonificacion.Bonificacion;
import edu.ort.da.obligatorioda.dominio.puesto.Puesto;
import edu.ort.da.obligatorioda.dominio.puesto.Tarifa;
import edu.ort.da.obligatorioda.dominio.transito.Transito;
import edu.ort.da.obligatorioda.dominio.usuario.Administrador;
import edu.ort.da.obligatorioda.dominio.usuario.EstadoPropietario;
import edu.ort.da.obligatorioda.dominio.usuario.Propietario;
import edu.ort.da.obligatorioda.dominio.usuario.Usuario;
import edu.ort.da.obligatorioda.dominio.vehiculo.Vehiculo;

import java.time.LocalDateTime;

import edu.ort.da.obligatorioda.Exceptions.PeajeException;

public class Fachada{
	private static Fachada instancia;
	private SistemaTransito sTransito = new SistemaTransito();
	private SistemaPuesto sPuesto = new SistemaPuesto();
	private SistemaBonificacion sBonificacion = new SistemaBonificacion();
	private SistemaEstado sEstado = new SistemaEstado();
	private SistemaUsuario sUsuario = new SistemaUsuario();
	private SistemaVehiculos sVehiculos = new SistemaVehiculos();

	private Fachada() {}

	public static Fachada getInstancia() {
		return instancia == null ? instancia = new Fachada() : instancia;
	}

	// ############################## Metodos para agregar ##############################

	public void addUsuario(Usuario usuario) {
		sUsuario.addUsuario(usuario);
	}

	public void addEstado(EstadoPropietario estado){
		sEstado.addEstado(estado);
	}

	public void addBonificacion(Bonificacion bonificacion){
		sBonificacion.addBonificacion(bonificacion);
	}

	public void addPuesto(Puesto puesto){
		sPuesto.addPuesto(puesto);
	}

	public void addTransito(Transito transito){
		sTransito.addTransito(transito);
	}

	public void addVehiculo(Vehiculo vehiculo) {
		sVehiculos.addVehiculo(vehiculo);
	}

	// ############################## Metodos de CU login y logout ##############################

	public Propietario loginPropietario(String cedula, String password) throws PeajeException{
		return sUsuario.loginPropietario(cedula, password);
	}
	
	public Administrador loginAdministrador(String cedula, String password) throws PeajeException {
		return sUsuario.loginAdministrador(cedula, password);
	}

	public void cerrarSesionAdministrador(Usuario administrador) {
		sUsuario.cerrarSesionAdministrador(administrador);
	}

	// ############################## Metodos de CU Asignar Bonificaciones ##############################

	public List<Bonificacion> getBonificaciones() {
		return sBonificacion.getBonificaciones();
	}

	public List<Puesto> getPuestos() {
		return sPuesto.getPuestos();
	}

	public List<EstadoPropietario> getEstadosPropietario() {
		return sEstado.getEstadosPropietario();
	}

	public Propietario getPropietarioPorCedula(String cedula) throws PeajeException {
		return sUsuario.getPropietarioPorCedula(cedula);
	}

	// ############################## Metodos de CU Tablero Propietario ##############################

	public int getCantidadDeTransitosConVehiculoDePropietario(Propietario propietario, Vehiculo vehiculo) {
		return sTransito.getCantidadDeTransitosConVehiculoDePropietario(propietario, vehiculo);
	}

	public double getMontoTotalDeTransitosConVehiculoDePropietario(Propietario propietario, Vehiculo vehiculo) {
		return sTransito.getMontoTotalDeTransitosConVehiculoDePropietario(propietario, vehiculo);
	}

	public List<Transito> getTransitosDePropietarioOrdenadosPorFechaYhoraDesc(Propietario propietario) {
		return sTransito.getTransitosDePropietarioOrdenadosPorFechaYhoraDesc(propietario);
	}

	// ############################## Metodos de CU Emular Transito ##############################

	public Transito emularTransito(Vehiculo vehiculo, Propietario propietario, Puesto puesto, Tarifa tarifaAplicada, LocalDateTime fecha) throws PeajeException {
		return sTransito.emularTransito(vehiculo, propietario, puesto, tarifaAplicada, fecha);
	}

	public Vehiculo getVehiculoPorMatricula(String matricula) throws PeajeException {
		return sVehiculos.getVehiculoPorMatricula(matricula);
	}

	public Propietario getPropietarioPorVehiculo(Vehiculo vehiculo) {
		return sUsuario.getPropietarioPorVehiculo(vehiculo);
	}
}