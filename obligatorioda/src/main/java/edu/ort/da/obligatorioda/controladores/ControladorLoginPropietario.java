package edu.ort.da.obligatorioda.controladores;

import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.ort.da.obligatorioda.Exceptions.PeajeException;
import edu.ort.da.obligatorioda.dominio.usuario.Usuario;
import edu.ort.da.obligatorioda.servicio.Fachada;
import jakarta.servlet.http.HttpSession;

//POST /acceso/propietario/login

@RestController
@RequestMapping("/acceso/propietario")
@Scope("session")
public class ControladorLoginPropietario extends ControladorLoginAbstracto {

	private static final String PROPIETARIO_STATE_KEY = "PROPIETARIO_STATE_KEY";

	@Override
	protected Usuario getUsuario(String cedula, String password) throws PeajeException {
		return Fachada.getInstancia().loginPropietario(cedula, password);
	}

	@Override
	protected void guardarEstadoUsuario(Usuario usuario, HttpSession sesion) {
		sesion.setAttribute(PROPIETARIO_STATE_KEY, usuario);
	}

	@Override
	protected Usuario getEstadoUsuario(HttpSession sesion) {
		return (Usuario) sesion.getAttribute(PROPIETARIO_STATE_KEY);
	}

	@Override
	protected String getDestinoLoginExitoso() {
		return "tableroPropietario.html";
	}

	@Override
	protected void eliminarSesion(HttpSession sesion) {
		sesion.removeAttribute(PROPIETARIO_STATE_KEY);
		sesion.invalidate();
	}

	@Override
	protected String getDestinoLogoutExitoso() {
		return "loginPropietario.html";
	}
}
