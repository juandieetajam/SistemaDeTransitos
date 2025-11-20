package edu.ort.da.obligatorioda.dtos;

import edu.ort.da.obligatorioda.dominio.bonificacion.Bonificacion;

public class BonificacionDto {
    private String nombreBonificacion;

    public BonificacionDto(Bonificacion bonificacion) {
        this.nombreBonificacion = bonificacion.getNombre();
    }

    public String getNombreBonificacion() {
        return nombreBonificacion;
    }

}
