package edu.ort.da.obligatorioda.servicio;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import edu.ort.da.obligatorioda.dominio.usuario.EstadoPropietario;

public class SistemaEstado {

	private Collection<EstadoPropietario> estadoPropietario;

	public SistemaEstado() {
		this.estadoPropietario = new ArrayList<>();
	}

	public List<EstadoPropietario> getEstadosPropietario() {
		return new ArrayList<>(estadoPropietario);
	}

	public void addEstado(EstadoPropietario estado) {
		if(estado != null){
			this.estadoPropietario.add(estado);
		}
	}
}
