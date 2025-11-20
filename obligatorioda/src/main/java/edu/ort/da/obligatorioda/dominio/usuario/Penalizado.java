package edu.ort.da.obligatorioda.dominio.usuario;

public class Penalizado extends EstadoPropietario {

    public Penalizado() {
        super("Penalizado");
    }

    @Override
    public boolean puedeRegistrarNotificacion() { return false; }

    @Override
    public boolean puedeIngresarAlSistema() { return true; }

    @Override
    public boolean puedeRealizarTransito() { return true; }

    @Override
    public boolean puedeAsignarBonificacion() { return false; }

    @Override
    public boolean puedeAplicarBonificacion() { return false; }
}
