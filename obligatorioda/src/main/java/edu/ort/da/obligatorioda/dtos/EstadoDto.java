package edu.ort.da.obligatorioda.dtos;

import edu.ort.da.obligatorioda.dominio.usuario.EstadoPropietario;

public class EstadoDto {
    private String nombreEstado;

    public EstadoDto(EstadoPropietario nombreEstado) {
        this.nombreEstado = nombreEstado.getNombreEstado();
    }

    public String getNombreEstado() {
        return nombreEstado;
    }
}
