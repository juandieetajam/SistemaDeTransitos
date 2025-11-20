package edu.ort.da.obligatorioda.dominio.usuario;

import java.time.LocalDateTime;

public class Sesion {

	private LocalDateTime fecha;
	private Administrador administrador;

	public Sesion(Administrador administrador) {
		this.fecha = LocalDateTime.now();
		this.administrador = administrador;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public Administrador getAdministrador() {
		return administrador;
	}

	@Override
	public boolean equals(Object obj) {
		if(this == obj) { return true; }
		if(!(obj instanceof Sesion)) { return false; }
		Sesion otraSesion = (Sesion) obj;
		return this.administrador.getCedula().equals(otraSesion.getAdministrador().getCedula());
	}
}
