package edu.ort.da.obligatorioda.dominio.bonificacion;

import edu.ort.da.obligatorioda.dominio.transito.Transito;
import edu.ort.da.obligatorioda.utils.FormaDeCalcularMonto;

public abstract class Bonificacion {

    private String nombre;
    private FormaDeCalcularMonto formaDeCalcular;

    public Bonificacion(String nombre, FormaDeCalcularMonto formaDeCalcular) {
        this.nombre = nombre;
        this.formaDeCalcular = formaDeCalcular;
    }

    public String getNombre() {
        return nombre;
    }

    public FormaDeCalcularMonto getFormaDeCalcular() {
        return formaDeCalcular;
    }

    public double aplicarBonificacion(Transito transito, boolean esPrimerTransito) {
        return formaDeCalcular.aplicarBonificacion(transito, esPrimerTransito);
    }
}