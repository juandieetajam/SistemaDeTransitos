package edu.ort.da.obligatorioda.dtos;

import edu.ort.da.obligatorioda.dominio.puesto.Tarifa;

public class TarifaDto {
    private String categoria;
    private double monto;

    public TarifaDto(Tarifa tarifa) {
        this.categoria = tarifa.getCategoria().getNombre();
        this.monto = tarifa.getMontoTarifa();
    }

    public String getCategoria() {
        return categoria;
    }

    public double getMonto() {
        return monto;
    }
}
