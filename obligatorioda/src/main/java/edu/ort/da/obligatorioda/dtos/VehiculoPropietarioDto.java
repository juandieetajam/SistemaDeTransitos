package edu.ort.da.obligatorioda.dtos;

import edu.ort.da.obligatorioda.dominio.vehiculo.Vehiculo;

public class VehiculoPropietarioDto {
    private String matricula;
    private String modelo;
    private String color;
    private int cantidadTransitos;
    private String montoTotalPagado;

    public VehiculoPropietarioDto(Vehiculo vehiculo, int cantidadTransitos, double montoTotalPagado) {
        this.matricula = vehiculo.getMatricula();
        this.modelo = vehiculo.getModelo();
        this.color = vehiculo.getColor();
        this.cantidadTransitos = cantidadTransitos;
        this.montoTotalPagado = "$ " + montoTotalPagado ;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getModelo() {
        return modelo;
    }

    public String getColor() {
        return color;
    }

    public int getCantidadTransitos() {
        return cantidadTransitos;
    }

    public String getMontoTotalPagado() {
        return montoTotalPagado;
    }
}
