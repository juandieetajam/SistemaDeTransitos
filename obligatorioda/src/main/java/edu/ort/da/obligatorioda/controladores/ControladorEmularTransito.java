package edu.ort.da.obligatorioda.controladores;

import edu.ort.da.obligatorioda.Exceptions.PeajeException;
import edu.ort.da.obligatorioda.dominio.puesto.Puesto;
import edu.ort.da.obligatorioda.dominio.puesto.Tarifa;
import edu.ort.da.obligatorioda.dominio.transito.Transito;
import edu.ort.da.obligatorioda.dominio.usuario.Propietario;
import edu.ort.da.obligatorioda.dominio.usuario.Usuario;
import edu.ort.da.obligatorioda.dominio.vehiculo.Vehiculo;
import edu.ort.da.obligatorioda.dtos.PuestoDto;
import edu.ort.da.obligatorioda.dtos.TarifaDto;
import edu.ort.da.obligatorioda.dtos.TransitoEmuladoDto;
import edu.ort.da.obligatorioda.servicio.Fachada;
import edu.ort.da.obligatorioda.utils.Respuesta;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

@RestController
@RequestMapping("/emularTransito")
@Scope("session")
public class ControladorEmularTransito {
	List<Puesto> puestos;

	@GetMapping("/vistaConectada")
	public List<Respuesta> inicializarVista(@SessionAttribute(name = "ADMIN_STATE_KEY", required = false) Usuario administrador) {

		if (administrador == null) {
			return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "loginAdministrador.html"));
		}

		puestos = (List<Puesto>) Fachada.getInstancia().getPuestos();
		
		return Respuesta.lista(respuestaPuestos(puestos));
	}

	@PostMapping("/cargarTarifas")
	public List<Respuesta> cargarTarifas(@RequestParam int idPuesto, @SessionAttribute(name = "ADMIN_STATE_KEY", required = false) Usuario administrador) {

	 	if (administrador == null) {
			return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "loginAdministrador.html"));
		}

	 	List<Tarifa> tarifas = puestos.get(idPuesto).getTarifas();;
	 	return Respuesta.lista(respuestaTarifa(tarifas));
	}

	@PostMapping("/emularTransito")
	public List<Respuesta> emularTransito(@RequestParam String matricula, @RequestParam String fecha, @RequestParam int posPuesto, @SessionAttribute(name = "ADMIN_STATE_KEY", required = false) Usuario administrador) throws PeajeException {

		if (administrador == null) {
			return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "loginAdministrador.html"));
		}

		if(posPuesto < 0) return Respuesta.lista(new Respuesta("error","Debe especificar un puesto"));
		if(matricula == null || matricula.isEmpty()) return Respuesta.lista(new Respuesta("error","Debe especificar una matrícula"));
		if(fecha == null || fecha.isEmpty()) return Respuesta.lista(new Respuesta("error","Debe especificar una fecha y hora"));

		Vehiculo vehiculo = Fachada.getInstancia().getVehiculoPorMatricula(matricula);
		Propietario propietario = (Propietario) Fachada.getInstancia().getPropietarioPorVehiculo(vehiculo);
		LocalDateTime fechaTransito = LocalDateTime.parse(fecha, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
		Tarifa tarifaAplicada = puestos.get(posPuesto).getTarifaPorCategoria(vehiculo.getCategoria());

		
		Transito nuevoTransito = Fachada.getInstancia().emularTransito(vehiculo, propietario, puestos.get(posPuesto), tarifaAplicada, fechaTransito);
		
		TransitoEmuladoDto transitoDto = new TransitoEmuladoDto(nuevoTransito);

		return Respuesta.lista(new Respuesta("resultadoEmularTransito", transitoDto), new Respuesta("exito", "Tránsito emulado con éxito"));
	}

	private Respuesta respuestaPuestos(List<Puesto> listaPuestos) {
		List<PuestoDto> puestosDto = new ArrayList<PuestoDto>();
		for(Puesto p : listaPuestos){
			puestosDto.add(new PuestoDto(p));
		}
		return new Respuesta("resultadoPuestos", puestosDto);
	}

	private Respuesta respuestaTarifa(List<Tarifa> listaTarifasPuesto) {
		List<TarifaDto> tarifasDto = new ArrayList<TarifaDto>();
		for(Tarifa tarifa : listaTarifasPuesto){
			tarifasDto.add(new TarifaDto(tarifa));
		}
		System.out.println("Tarifas cargadas: " + tarifasDto.size());
		return new Respuesta("resultadoTarifas", tarifasDto);
	}
}
