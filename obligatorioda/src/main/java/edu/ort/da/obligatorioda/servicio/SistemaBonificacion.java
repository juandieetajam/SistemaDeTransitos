package edu.ort.da.obligatorioda.servicio;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import edu.ort.da.obligatorioda.dominio.bonificacion.Bonificacion;

public class SistemaBonificacion {

	private Collection<Bonificacion> bonificaciones;

	public SistemaBonificacion() {
		this.bonificaciones = new ArrayList<>();
	}

	public void addBonificacion(Bonificacion bonificacion) {
		if (bonificacion != null) {
			bonificaciones.add(bonificacion);
		}
	}

	public List<Bonificacion> getBonificaciones() {
		return new ArrayList<>(bonificaciones);
	}
}
