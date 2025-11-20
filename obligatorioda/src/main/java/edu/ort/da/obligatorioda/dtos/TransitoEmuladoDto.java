package edu.ort.da.obligatorioda.dtos;

import edu.ort.da.obligatorioda.dominio.transito.Transito;

public class TransitoEmuladoDto {
    private String propietario;
    private String categoria;
    private String bonificacion;
    private String costoTransito;
    private String saldoPropietarioActualizado;

    public TransitoEmuladoDto(Transito transitoEmulado) {
        this.propietario = transitoEmulado.getPropietario().getNombreCompleto();
        this.categoria = transitoEmulado.getVehiculo().getCategoria().getNombre();
        this.bonificacion = transitoEmulado.getBonificacionPuesto() != null ? transitoEmulado.getBonificacionPuesto().getBonificacion().getNombre() : "Ninguna";
        this.costoTransito = "$ " + transitoEmulado.getMontoTotal();
        this.saldoPropietarioActualizado = "$ " + transitoEmulado.getPropietario().getSaldo();
    }

    public String getPropietario() {
        return propietario;
    }

    public String getCategoria() {
        return categoria;
    }
    public String getBonificacion() {
        return bonificacion;
    }
    public String getCostoTransito() {
        return costoTransito;
    }
    public String getSaldoPropietarioActualizado() {
        return saldoPropietarioActualizado;
    }
}
