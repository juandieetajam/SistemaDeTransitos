package edu.ort.da.obligatorioda.controladores;

import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.ort.da.obligatorioda.Exceptions.PeajeException;
import edu.ort.da.obligatorioda.dominio.usuario.Usuario;
import edu.ort.da.obligatorioda.servicio.Fachada;
import jakarta.servlet.http.HttpSession;

//POST /acceso/administrador/login

@RestController
@RequestMapping("/acceso/administrador")
@Scope("session")
public class ControladorLoginAdministrador extends ControladorLoginAbstracto {

	private static final String ADMIN_STATE_KEY = "ADMIN_STATE_KEY";

	@Override
	protected Usuario getUsuario(String cedula, String password) throws PeajeException {
		return Fachada.getInstancia().loginAdministrador(cedula, password);
	}

	@Override
	protected void guardarEstadoUsuario(Usuario usuario, HttpSession sesion) {
		sesion.setAttribute(ADMIN_STATE_KEY, usuario);
	}

	@Override
	protected Usuario getEstadoUsuario(HttpSession sesion) {
		return (Usuario) sesion.getAttribute(ADMIN_STATE_KEY);
	}

	@Override
	protected String getDestinoLoginExitoso() {
		return "menuAdministrador.html";
	}

	@Override
	protected void eliminarSesion(HttpSession sesion) {
		Usuario usuario = getEstadoUsuario(sesion);
		Fachada.getInstancia().cerrarSesionAdministrador(usuario);
		sesion.removeAttribute(ADMIN_STATE_KEY);
		sesion.invalidate();
	}

	@Override
	protected String getDestinoLogoutExitoso() {
		return "loginAdministrador.html";
	}
}
