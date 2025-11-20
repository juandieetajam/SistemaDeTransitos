package edu.ort.da.obligatorioda.dominio.bonificacion;

import java.time.LocalDateTime;

import edu.ort.da.obligatorioda.dominio.puesto.Puesto;

public class BonificacionPuesto {

    private LocalDateTime fecha;
    private Puesto puesto;
    private Bonificacion bonificacion;

    public BonificacionPuesto(Puesto puesto, Bonificacion bonificacion) {
        this.fecha = LocalDateTime.now();
        this.puesto = puesto;
        this.bonificacion = bonificacion;
    }

    public Bonificacion getBonificacion() { return bonificacion; }
    public Puesto getPuesto() { return puesto; }
    public LocalDateTime getFecha() { return fecha; }

    @Override
    public boolean equals(Object obj) {
        return this.getPuesto().equals(((BonificacionPuesto) obj).getPuesto());
    }
}