package edu.ort.da.obligatorioda.controladores;

import edu.ort.da.obligatorioda.servicio.Fachada;
import edu.ort.da.obligatorioda.utils.Respuesta;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

import edu.ort.da.obligatorioda.Exceptions.PeajeException;
import edu.ort.da.obligatorioda.dominio.bonificacion.Bonificacion;
import edu.ort.da.obligatorioda.dominio.bonificacion.BonificacionPuesto;
import edu.ort.da.obligatorioda.dominio.puesto.Puesto;
import edu.ort.da.obligatorioda.dominio.usuario.Propietario;
import edu.ort.da.obligatorioda.dominio.usuario.Usuario;
import edu.ort.da.obligatorioda.dtos.BonificacionDto;
import edu.ort.da.obligatorioda.dtos.PropietarioDto;
import edu.ort.da.obligatorioda.dtos.PuestoDto;

@RestController
@RequestMapping("/asignarBonificaciones")
@Scope("session") 
public class ControladorAsignarBonificaciones {
	List<Bonificacion> bonificaciones;
	List<Puesto> puestos;
	Propietario propietario;

	//Primero un inicializar vista que cargue los datos necesarios, al principio le pega a este endpoint verifica que hay alguien logueado
	// sino redirige a login.
	@GetMapping("/vistaConectada")
	public List<Respuesta> inicializarVista(@SessionAttribute(name = "ADMIN_STATE_KEY", required = false) Usuario administrador) {

		if (administrador == null) {
			return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "loginAdministrador.html"));
		}

		// Carga de datos
		bonificaciones = (List<Bonificacion>) Fachada.getInstancia().getBonificaciones();
		puestos = (List<Puesto>) Fachada.getInstancia().getPuestos();
		
		//Asignar a la vista los datos cargados	
		return Respuesta.lista(respuestaBonificaciones(bonificaciones), respuestaPuestos(puestos));
	}

	@PostMapping("/obtenerDatosPropietario")
	public List<Respuesta> getDatosPropietario(@RequestParam String cedula) throws PeajeException {

		//obtener propietario
		this.propietario = Fachada.getInstancia().getPropietarioPorCedula(cedula);

		//Mostrar los datos personales y sus bonificaciones
		return Respuesta.lista(respuestaPropietario());
	}

	// asigna bonificaciones a propietarios en puestos específicos
	@PostMapping("/asignarBonificacion")
	public List<Respuesta> asignarBonificacion(@RequestParam int posBonificacion, @RequestParam int posPuesto) throws PeajeException {

		//Revisar que obtener aca si el objeto o el id (para despúes)
		if(posBonificacion < 0) return Respuesta.lista(new Respuesta("error","Debe especificar una bonificación"));
		if(posPuesto < 0) return Respuesta.lista(new Respuesta("error","Debe especificar un puesto"));
		if(propietario == null) return Respuesta.lista(new Respuesta("error","Debe especificar un propietario"));

		BonificacionPuesto nuevo = new BonificacionPuesto(puestos.get(posPuesto), bonificaciones.get(posBonificacion));
		propietario.addBonificacionPuesto(nuevo);

		//Retornar la lista de bonificacionPuesto 
		return Respuesta.lista(respuestaPropietario(), limpiarFormulario());
	}

	//Limpieza de formulario en la vista
	private Respuesta limpiarFormulario() {
		return new Respuesta("limpiarFormulario", true);
	}

	// Transformaciones a DTO y respuestas
	private Respuesta respuestaPuestos(List<Puesto> listaPuestos) {
		List<PuestoDto> puestosDto = new ArrayList<PuestoDto>();
		for(Puesto p : listaPuestos){
			puestosDto.add(new PuestoDto(p));
		}
		return new Respuesta("resultadoPuestos", puestosDto);
	}

	private Respuesta respuestaBonificaciones(List<Bonificacion> listaBonificaciones){
		List<BonificacionDto> bonificacionesDto = new ArrayList<BonificacionDto>();
		for(Bonificacion b : listaBonificaciones){
			bonificacionesDto.add(new BonificacionDto(b));
		}
		return new Respuesta("resultadoBonificaciones", bonificacionesDto);
	}

	private Respuesta respuestaPropietario(){
		return new Respuesta("datosPropietario", new PropietarioDto(propietario));
	}
}
