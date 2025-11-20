package edu.ort.da.obligatorioda.dtos;

import java.util.ArrayList;
import java.util.List;

import edu.ort.da.obligatorioda.dominio.bonificacion.BonificacionPuesto;
import edu.ort.da.obligatorioda.dominio.usuario.Propietario;

public class PropietarioDto {

    private String nombre;
    private String cedula;
    private String estado;
    private double saldo;
    private List<BonificacionPuestoDto> bonificacionesPuestos = new ArrayList<>();

    public PropietarioDto(Propietario propietario) {
        this.nombre = propietario.getNombreCompleto();
        this.cedula = propietario.getCedula();
        this.estado = propietario.getEstadoPropietario().getNombreEstado();
        this.saldo = propietario.getSaldo();

        List<BonificacionPuesto> bonificacionesPropietario = propietario.getBonificacionesAsignadas();
        for(BonificacionPuesto bp : bonificacionesPropietario) {
            this.bonificacionesPuestos.add(new BonificacionPuestoDto(bp));
        }
    }

    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public String getEstado() {
        return estado;
    }

    public List<BonificacionPuestoDto> getBonificacionesPuestos() {
        return bonificacionesPuestos;
    }

    public double getSaldo() {
        return saldo;
    }
}
