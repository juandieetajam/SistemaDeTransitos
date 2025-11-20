package edu.ort.da.obligatorioda.dominio.puesto;

import edu.ort.da.obligatorioda.dominio.vehiculo.Categoria;

public class Tarifa {
	private double montoTarifa;
	private Categoria categoria;

	public Tarifa(double montoTarifa, Categoria categoria) {
		this.montoTarifa = montoTarifa;
		this.categoria = categoria;
	}

	public double getMontoTarifa() {
		return montoTarifa;
	}	

	public Categoria getCategoria() {
		return categoria;
	}
}
