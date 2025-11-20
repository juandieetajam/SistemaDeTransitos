package edu.ort.da.obligatorioda.dtos;

import edu.ort.da.obligatorioda.dominio.puesto.Puesto;

public class PuestoDto {
    private String nombrePuesto;

    public PuestoDto(Puesto p) {
        this.nombrePuesto = p.getNombrePuesto();
    }

    public String getNombrePuesto() {
        return nombrePuesto;
    }
}
