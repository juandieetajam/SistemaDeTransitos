package edu.ort.da.obligatorioda.dtos;

import java.time.format.DateTimeFormatter;
import edu.ort.da.obligatorioda.dominio.bonificacion.BonificacionPuesto;

public class BonificacionPuestoDto {
    
    private String nombreBonificacion;
    private String nombrePuesto;
    private String fecha;

    public BonificacionPuestoDto(BonificacionPuesto bonificacionPuesto) {
        this.nombreBonificacion = bonificacionPuesto.getBonificacion().getNombre();
        this.nombrePuesto = bonificacionPuesto.getPuesto().getNombrePuesto();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        this.fecha = bonificacionPuesto.getFecha().format(formatter);
    }

    public String getNombreBonificacion() {
        return nombreBonificacion;
    }

    public String getNombrePuesto() {
        return nombrePuesto;
    }

    public String getFecha() {
        return fecha;
    }
}
