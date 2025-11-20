package edu.ort.da.obligatorioda.dtos;

import java.time.format.DateTimeFormatter;

import edu.ort.da.obligatorioda.dominio.usuario.Notificacion;

public class NotificacionDto {
    private String mensaje;
    private String fecha;

    public NotificacionDto(Notificacion notificacion) {
        this.mensaje = notificacion.getMensaje();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        this.fecha = notificacion.getFecha().format(formatter);
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getFecha() {
        return fecha;
    }
}
