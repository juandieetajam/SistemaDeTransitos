package edu.ort.da.obligatorioda.controladores;

import edu.ort.da.obligatorioda.utils.Respuesta;
import edu.ort.da.obligatorioda.Exceptions.PeajeException;
import edu.ort.da.obligatorioda.dominio.usuario.Usuario;

import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;

import java.util.List;

public abstract class ControladorLoginAbstracto {

	@PostMapping("login")
	public List<Respuesta> login(HttpSession sesion, String cedula, String password) throws PeajeException {
		Usuario usuario = getUsuario(cedula, password);
		if(usuario != null){
			guardarEstadoUsuario(usuario, sesion);
			return Respuesta.lista(new Respuesta("loginExitoso", getDestinoLoginExitoso()));
		} else {
			return Respuesta.lista(new Respuesta("accesoDenegado", getDestinoLogoutExitoso()));
		}
	}

	protected abstract Usuario getUsuario(String cedula, String password) throws PeajeException;
	protected abstract void guardarEstadoUsuario(Usuario usuario, HttpSession sesion);
	protected abstract String getDestinoLoginExitoso();

	@PostMapping("logout")
	public List<Respuesta> logout(HttpSession sesion) {
		Usuario usuario = getEstadoUsuario(sesion);
		if (usuario != null) {
			eliminarSesion(sesion);
			return Respuesta.lista(new Respuesta("logoutExitoso", getDestinoLogoutExitoso()));
		} else {
			return Respuesta.lista(new Respuesta("noHayUsuarioLogueado", getDestinoLogoutExitoso()));
		}
	}
	
	protected abstract Usuario getEstadoUsuario(HttpSession sesion);
	protected abstract void eliminarSesion(HttpSession sesion);
	protected abstract String getDestinoLogoutExitoso();
}
