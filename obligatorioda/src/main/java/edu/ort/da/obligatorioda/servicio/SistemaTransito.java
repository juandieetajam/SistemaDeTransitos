package edu.ort.da.obligatorioda.servicio;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;

import edu.ort.da.obligatorioda.Exceptions.PeajeException;
import edu.ort.da.obligatorioda.dominio.puesto.Puesto;
import edu.ort.da.obligatorioda.dominio.puesto.Tarifa;
import edu.ort.da.obligatorioda.dominio.usuario.Propietario;
import edu.ort.da.obligatorioda.dominio.vehiculo.Vehiculo;

import java.util.List;

import edu.ort.da.obligatorioda.dominio.transito.Transito;

import java.time.LocalDateTime;

public class SistemaTransito {

	private Collection<Transito> listaTransitos;

	public SistemaTransito() {
		this.listaTransitos = new ArrayList<>();
	}

	// Cambiar la implementacion para crear un transito y guardarlo
	public void addTransito(Transito transito) {
		this.listaTransitos.add(transito);
	}

	private List<Transito> getTransitosFiltrados(Propietario propietario, Vehiculo vehiculo) {
		List<Transito> transitosFiltrados = new ArrayList<>();
		for (Transito transito : listaTransitos) {
			if (vehiculo == null) {
				if (transito.getPropietario().equals(propietario)) {
					transitosFiltrados.add(transito);
				}
			} else {
				if (transito.getPropietario().equals(propietario) && transito.getVehiculo().equals(vehiculo)) {
					transitosFiltrados.add(transito);
				}
			}
		}
		return transitosFiltrados;
	}

	public List<Transito> getTransitosDePropietarioOrdenadosPorFechaYhoraDesc(Propietario propietario) {
		List<Transito> transitosFiltrados = getTransitosFiltrados(propietario, null);
		transitosFiltrados.sort(Comparator.comparing(Transito::getFecha).reversed());
		return transitosFiltrados;
	}

	private List<Transito> getTransitosPorPropietarioYVehiculo(Propietario propietario, Vehiculo vehiculo) {
		List<Transito> transitosFiltrados = getTransitosFiltrados(propietario, vehiculo);
		return transitosFiltrados;
	}

	public int getCantidadDeTransitosConVehiculoDePropietario(Propietario propietario, Vehiculo vehiculo) {
		return getTransitosPorPropietarioYVehiculo(propietario, vehiculo).size();
	}

	public double getMontoTotalDeTransitosConVehiculoDePropietario(Propietario propietario, Vehiculo vehiculo) {
		List<Transito> transitos = getTransitosPorPropietarioYVehiculo(propietario, vehiculo);
		double montoTotal = 0;
		for (Transito transito : transitos) {
			montoTotal += transito.getMontoTotal();
		}
		return montoTotal;
	}

	// ############################## Metodos de CU Emular Transito ##############################

	private boolean verificarSiEsPrimerTransitoDelDia(Propietario propietario, Vehiculo vehiculo, Puesto puesto, LocalDateTime fecha) {
		List<Transito> transitosFiltrados = getTransitosFiltrados(propietario, vehiculo);
		for (Transito transito : transitosFiltrados) {
			if(transito.ocurrioEn(puesto, fecha)) {
				return false;
			}
		}
		return true;
	}

	public Transito emularTransito(Vehiculo vehiculo, Propietario propietario, Puesto puesto, Tarifa tarifaAplicada, LocalDateTime fecha) throws PeajeException {
		propietario.validarPuedeRelizarTransito(tarifaAplicada.getMontoTarifa());

		boolean esPrimerTransitoDelDia  = verificarSiEsPrimerTransitoDelDia(propietario, vehiculo, puesto, fecha);
		Transito nuevoTransito = new Transito(propietario, vehiculo, puesto, tarifaAplicada, fecha);
		propietario.addNotificacionTransitoRealizado(puesto.getNombrePuesto(), vehiculo.getMatricula());
		nuevoTransito.calcularPrecioFinal(esPrimerTransitoDelDia);
		listaTransitos.add(nuevoTransito);
		propietario.seRealizoTransitoCorrectamente();

		return nuevoTransito;
	}
	

}
