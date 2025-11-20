package edu.ort.da.obligatorioda.controladores;

import edu.ort.da.obligatorioda.dominio.observer.Observable;
import edu.ort.da.obligatorioda.dominio.observer.Observador;
import edu.ort.da.obligatorioda.dominio.transito.Transito;
import edu.ort.da.obligatorioda.dominio.usuario.Notificacion;
import edu.ort.da.obligatorioda.dominio.usuario.Propietario;
import edu.ort.da.obligatorioda.dominio.vehiculo.Vehiculo;
import edu.ort.da.obligatorioda.dtos.NotificacionDto;
import edu.ort.da.obligatorioda.dtos.PropietarioDto;
import edu.ort.da.obligatorioda.dtos.TransitoDto;
import edu.ort.da.obligatorioda.dtos.VehiculoPropietarioDto;
import edu.ort.da.obligatorioda.servicio.Fachada;
import edu.ort.da.obligatorioda.utils.Respuesta;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.http.MediaType;
import edu.ort.da.obligatorioda.utils.ConexionNavegador;

@RestController
@RequestMapping("/tableroPropietario")
@Scope("session")
public class ControladorTableroPropietario implements Observador {

	private final ConexionNavegador conexionNavegador;

	public ControladorTableroPropietario(@Autowired ConexionNavegador conexionNavegador) {
		this.conexionNavegador = conexionNavegador;
	}

	@GetMapping(value = "/registrarSSE", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
	public SseEmitter registrarSSE() {
		// Establecer la conexión SSE con el navegador en este caso el menú admin
		conexionNavegador.conectarSSE();
		return conexionNavegador.getConexionSSE();
	}

	@GetMapping("/vistaConectada")
	public List<Respuesta> inicializarVista(
		@SessionAttribute(name = "PROPIETARIO_STATE_KEY", required = false) Propietario propietario) {
		if (propietario == null) {
			return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "loginPropietario.html"));
		}

		propietario.agregar(this);

		return Respuesta.lista(respuestaDatosPropietario(propietario),
				respuestaVehiculosPropietario(propietario),
				respuestaNotificacionesPropietario(propietario),
				respuestaDatosTransitosPropietario(propietario));
	}

	@PostMapping("/borrarNotificaciones")
	public List<Respuesta> borrarNotificaciones(
			@SessionAttribute(name = "PROPIETARIO_STATE_KEY", required = false) Propietario propietario) {
		if (propietario == null) {
			return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "loginPropietario.html"));
		}
		if (propietario.getNotificaciones().isEmpty()) {
			return Respuesta.lista(new Respuesta("error", "No hay notificaciones para borrar."));
		}
		propietario.borrarNotificaciones();
		return Respuesta.lista(respuestaNotificacionesPropietario(propietario));
	}

	// Devuelve los datos de los transitos del propietario en formato DTO
	private Respuesta respuestaDatosTransitosPropietario(Propietario propietario) {
		List<Transito> transitosPropietario = Fachada.getInstancia()
				.getTransitosDePropietarioOrdenadosPorFechaYhoraDesc(propietario);

		if (transitosPropietario.isEmpty()) {
			return new Respuesta("transitosPropietarioVacio", "No hay transitos registrados");
		}

		List<TransitoDto> transitosDto = new ArrayList<>();
		for (Transito transito : transitosPropietario) {
			transitosDto.add(new TransitoDto(transito));
		}
		return new Respuesta("transitosPropietario", transitosDto);
	}

	// Devuelve los datos de los vehiculos del propietario en formato DTO
	private Respuesta respuestaVehiculosPropietario(Propietario propietario) {
		List<Vehiculo> vehiculosPropietario = propietario.getVehiculos();

		if (vehiculosPropietario.isEmpty()) {
			return new Respuesta("vehiculosPropietarioVacias", "No hay vehiculos registrados");
		}

		List<VehiculoPropietarioDto> vehiculosDto = new ArrayList<>();
		for (Vehiculo vehiculo : vehiculosPropietario) {
			vehiculosDto.add(new VehiculoPropietarioDto(vehiculo,
					Fachada.getInstancia().getCantidadDeTransitosConVehiculoDePropietario(propietario, vehiculo),
					Fachada.getInstancia().getMontoTotalDeTransitosConVehiculoDePropietario(propietario, vehiculo)));
		}
		return new Respuesta("vehiculosPropietario", vehiculosDto);
	}

	// Devuelve los datos personales del propietario en formato DTO
	private Respuesta respuestaDatosPropietario(Propietario propietario) {
		return new Respuesta("datosPropietario", new PropietarioDto(propietario));
	}

	// Devuelve las notificaciones del propietario ordenadas por fecha descendente
	// en formato DTO
	private Respuesta respuestaNotificacionesPropietario(Propietario propietario) {
		List<Notificacion> notificacionesPropietario = propietario.getNotificaciones();

		if (notificacionesPropietario.isEmpty()) {
			return new Respuesta("notificacionesVacias", "No hay notificaciones registradas");
		}

		List<Notificacion> notificacionesOrdenadas = new ArrayList<>(notificacionesPropietario);
		notificacionesOrdenadas.sort(Comparator.comparing(Notificacion::getFecha).reversed());

		List<NotificacionDto> notificacionesDto = new ArrayList<>();
		for (Notificacion notificacion : notificacionesOrdenadas) {
			notificacionesDto.add(new NotificacionDto(notificacion));
		}
		return new Respuesta("notificacionesPropietario", notificacionesDto);
	}

	@Override
	public void actualizar(Observable origen, Object evento) {
		if (Propietario.Eventos.SALDO_ACTUALIZADO.equals(evento)
				|| Propietario.Eventos.BONIFICACION_ASIGNADA.equals(evento)
				|| Propietario.Eventos.ESTADO_ACTUALIZADO.equals(evento)) {
			conexionNavegador.enviarJSON(Respuesta.lista(respuestaDatosPropietario((Propietario) origen)));
		}

		if (Propietario.Eventos.NOTIFICACION_AGREGADA.equals(evento)) {
			conexionNavegador.enviarJSON(Respuesta.lista(respuestaNotificacionesPropietario((Propietario) origen)));
		}

		if (Propietario.Eventos.TRANSITO_REALIZADO.equals(evento)) {
			conexionNavegador.enviarJSON(Respuesta.lista(respuestaDatosTransitosPropietario((Propietario) origen), respuestaVehiculosPropietario((Propietario)origen)));
		}
	}
}
