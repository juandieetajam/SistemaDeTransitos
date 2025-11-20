package edu.ort.da.obligatorioda.dtos;

import java.time.format.DateTimeFormatter;

import edu.ort.da.obligatorioda.dominio.transito.Transito;

public class TransitoDto {

    private String puesto;
    private String matricula;
    private String categoria;
    private String bonificacion;
    private String fecha;
    private String hora;
    private String propietario;

    private String montoTarifa;
    private String montoBonificacion;
    private String montoPagado;
    

    public TransitoDto(Transito transito) {
        this.puesto = transito.getPuesto().getNombrePuesto();
        this.propietario = transito.getPropietario().getNombreCompleto();
        this.matricula = transito.getVehiculo().getMatricula();
        this.categoria = transito.getVehiculo().getCategoria().getNombre();
        this.montoTarifa = "$ " + transito.getTarifa().getMontoTarifa();
        this.bonificacion = transito.getBonificacionPuesto() != null ? transito.getBonificacionPuesto().getBonificacion().getNombre() : "Ninguna";
        this.montoBonificacion = "-$ " + transito.getMontoBonificacion();
        this.montoPagado = "$ " + transito.getMontoTotal();
        this.fecha = transito.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        this.hora = transito.getFecha().format(DateTimeFormatter.ofPattern("HH:mm"));
    }  

    public String getPuesto() { return puesto; }
    public String getMatricula() { return matricula; }
    public String getCategoria() { return categoria; }
    public String getBonificacion() { return bonificacion; }
    public String getFecha() { return fecha; }
    public String getHora() { return hora; }
    public String getMontoTarifa() { return montoTarifa; }
    public String getMontoBonificacion() { return montoBonificacion; }
    public String getMontoPagado() { return montoPagado; }
    public String getPropietario() { return propietario; }
}
