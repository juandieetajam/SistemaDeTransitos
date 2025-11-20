package edu.ort.da.obligatorioda.servicio;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import edu.ort.da.obligatorioda.dominio.usuario.Administrador;
import edu.ort.da.obligatorioda.dominio.usuario.Propietario;
import edu.ort.da.obligatorioda.dominio.usuario.Sesion;
import edu.ort.da.obligatorioda.dominio.usuario.Usuario;
import edu.ort.da.obligatorioda.dominio.vehiculo.Vehiculo;
import edu.ort.da.obligatorioda.Exceptions.PeajeException;

public class SistemaUsuario{

	private Collection<Usuario> usuarios;
	private Collection<Sesion> sesiones;

	public SistemaUsuario() {
		this.usuarios = new ArrayList<>();
		this.sesiones = new ArrayList<>();
	}

	public List<Sesion> getSesiones() {
		return new ArrayList<>(sesiones);
	}

	public void addUsuario(Usuario usuario) {
		if (usuario != null) {
			usuarios.add(usuario);
		}
	}

	public void addSesion(Sesion sesion) {
		if (sesion != null) {
			sesiones.add(sesion);
		}
	}

	public void eliminarSesion(Sesion sesion) {
		if (sesion != null) {
			sesiones.remove(sesion);
		}
	}

	// ############################## Metodos de login propietario y Administrador ##############################

	// # VERSION LOGIN 1
	private Usuario login(String cedula, String password) {
		Usuario usuario = getUsuarioPorCedula(cedula);
		if (usuario != null && usuario.esPasswordCorrecto(password)) {
			return usuario;
		}
		return null;
	}

	public Propietario loginPropietario(String cedula, String password) throws PeajeException {
		Usuario usuario = login(cedula, password);
		if (usuario instanceof Propietario propietario) {
			if (!propietario.puedeIngresarAlSistema()) {
				throw new PeajeException("Usuario deshabilitado, no puede ingresar al sistema");
			}
			return propietario;
		}
		throw new PeajeException("Acceso denegado");
	}

	public Administrador loginAdministrador(String cedula, String password) throws PeajeException {
		Usuario usuario = login(cedula, password);
		if (usuario instanceof Administrador administrador) {
			if (administradorEstaLogueado(administrador)) {
				throw new PeajeException("Ud. Ya está logueado");
			}
			Sesion nuevaSesion = new Sesion(administrador);
			addSesion(nuevaSesion);
			return administrador;
		}
		throw new PeajeException("Acceso denegado");
	}


	// Auxiliares
	private boolean administradorEstaLogueado(Administrador administrador) {
		for (Sesion sesion : sesiones) {
			if (sesion.getAdministrador().equals(administrador)) {
				return true;
			}
		}
		return false;
	}

	public void cerrarSesionAdministrador(Usuario administrador) {
		Sesion sesionACerrar = null;
		for (Sesion sesion : sesiones) {
			if (sesion.getAdministrador().equals(administrador)) {
				sesionACerrar = sesion;
				break;
			}
		}
		if (sesionACerrar != null) {
			eliminarSesion(sesionACerrar);
		}
	}

	// ##############################################################################################################

	private Usuario getUsuarioPorCedula(String cedula) {
		for (Usuario usuario : usuarios) {
			if (usuario.getCedula().equals(cedula)) {
				return usuario;
			}
		}
		return null;
	}

	public Propietario getPropietarioPorCedula(String cedula) throws PeajeException {
		Usuario usuario = getUsuarioPorCedula(cedula);
		if (usuario instanceof Propietario propietario) {
			return propietario;
		}
		throw new PeajeException("No existe el propietario");
	}


	// ##############################################################################################################

	public Propietario getPropietarioPorVehiculo(Vehiculo vehiculo) {
		for (Usuario u : usuarios) {
			if (u instanceof Propietario propietario) {
				if (propietario.esVehiculoDePropietario(vehiculo)) {
					return propietario;
				}
			}
		}
		return null;
	}

}