package edu.ort.da.obligatorioda.dominio.puesto;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import edu.ort.da.obligatorioda.dominio.vehiculo.Categoria;

public class Puesto {

	private String nombrePuesto;
	private Collection<Tarifa> tarifas;

	// constructor
	public Puesto(String nombrePuesto) {
		this.nombrePuesto = nombrePuesto;
		this.tarifas = new ArrayList<>();
	}

	public String getNombrePuesto() {
		return nombrePuesto;
	}

	public List<Tarifa> getTarifas() {
		return new ArrayList<>(tarifas);
	}

	public void addTarifa(Tarifa tarifa) {
		this.tarifas.add(tarifa);
	}

	public Tarifa getTarifaPorCategoria(Categoria categoria) {
		for (Tarifa tarifa : tarifas) {
			if (tarifa.getCategoria().equals(categoria)) {
				return tarifa;
			}
		}
		return null;
	}
}
