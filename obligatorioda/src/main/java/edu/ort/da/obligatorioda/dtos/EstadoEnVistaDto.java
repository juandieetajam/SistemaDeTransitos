package edu.ort.da.obligatorioda.dtos;

import java.util.List;

public class EstadoEnVistaDto {
    private final String posEstadoPropietario;
    private final List<EstadoDto> listaEstados;

    public EstadoEnVistaDto(int posEstadoPropietario, List<EstadoDto> listaEstados) {
        this.posEstadoPropietario = String.valueOf(posEstadoPropietario);
        this.listaEstados = listaEstados;
    }

    public String getPosEstadoPropietario() {
        return posEstadoPropietario;
    }

    public List<EstadoDto> getListaEstados() {
        return this.listaEstados;
    }
}