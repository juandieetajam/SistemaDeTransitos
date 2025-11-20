package edu.ort.da.obligatorioda.controladores;

import edu.ort.da.obligatorioda.Exceptions.PeajeException;
import edu.ort.da.obligatorioda.dominio.usuario.EstadoPropietario;
import edu.ort.da.obligatorioda.dominio.usuario.Propietario;
import edu.ort.da.obligatorioda.dominio.usuario.Usuario;
import edu.ort.da.obligatorioda.dtos.EstadoDto;
import edu.ort.da.obligatorioda.dtos.EstadoEnVistaDto;
import edu.ort.da.obligatorioda.dtos.PropietarioDto;
import edu.ort.da.obligatorioda.servicio.Fachada;
import edu.ort.da.obligatorioda.utils.Respuesta;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

@RestController
@RequestMapping("/cambiarEstadoPropietario")
@Scope("session")
public class ControladorCambiarEstadoPropietario {

	private Propietario propietario;
	private List<EstadoPropietario> estadosSistema;

	@PostMapping("/obtenerDatosPropietario")
	public List<Respuesta> getDatosPropietario(@RequestParam String cedula,
			@SessionAttribute(name = "ADMIN_STATE_KEY", required = false) Usuario administrador) throws PeajeException {

		if (administrador == null) {
			return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "loginAdministrador.html"));
		}

		this.propietario = Fachada.getInstancia().getPropietarioPorCedula(cedula);
		this.estadosSistema = Fachada.getInstancia().getEstadosPropietario();

		return Respuesta.lista((respuestaDatosPropietario()), respuestaEstadoPropietario(estadosSistema));
	}

	private Respuesta respuestaDatosPropietario() {
		return new Respuesta("datosPropietario", new PropietarioDto(propietario));
	}

	private Respuesta respuestaEstadoPropietario(List<EstadoPropietario> estadosSistema) {
		int posEstadoPropietario = estadosSistema.indexOf(propietario.getEstadoPropietario());
		List<EstadoDto> estadosDto = new ArrayList<>();

		for (EstadoPropietario estado : estadosSistema) {
			estadosDto.add(new EstadoDto(estado));
		}
		
		EstadoEnVistaDto estadosEnVista = new EstadoEnVistaDto(posEstadoPropietario, estadosDto);

		System.out.println(estadosEnVista.getPosEstadoPropietario());
		return new Respuesta("datosEstados", estadosEnVista);
	}

	@PostMapping("/cambiarEstado")
	public List<Respuesta> cambiarEstado(@RequestParam int idNuevoEstado,
			@SessionAttribute(name = "ADMIN_STATE_KEY", required = false) Usuario administrador) throws PeajeException {

		if (administrador == null) {
			return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "loginAdministrador.html"));
		}

		if (idNuevoEstado < 0) {
			return Respuesta.lista(new Respuesta("error", "Debe seleccionar un estado"));
		}

		EstadoPropietario estadoAcambiar = estadosSistema.get(idNuevoEstado);
		propietario.setEstadoPropietario(estadoAcambiar);
		return Respuesta.lista(respuestaDatosPropietario(),
				new Respuesta("exito", "El estado del propietario ha sido cambiado exitosamente."), new Respuesta("limpiarFormulario", true));
	}
}
