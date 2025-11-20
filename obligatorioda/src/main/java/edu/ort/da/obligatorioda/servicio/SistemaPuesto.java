package edu.ort.da.obligatorioda.servicio;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import edu.ort.da.obligatorioda.dominio.puesto.Puesto;

public class SistemaPuesto {

	private Collection<Puesto> puestos;

	public SistemaPuesto() {
		this.puestos = new ArrayList<>();
	}

	public List<Puesto> getPuestos() {
		return new ArrayList<>(puestos);
	}

	public void addPuesto(Puesto puesto) {
		if (puesto != null) {
			this.puestos.add(puesto);
		}
	}
}
