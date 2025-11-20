package edu.ort.da.obligatorioda.dominio.usuario;

public class Deshabilitado extends EstadoPropietario {

    public Deshabilitado() {
        super("Deshabilitado");
    }

    @Override
    public boolean puedeRegistrarNotificacion() { return false; }

    @Override
    public boolean puedeIngresarAlSistema() { return false; }

    @Override
    public boolean puedeRealizarTransito() { return false; }

    @Override
    public boolean puedeAsignarBonificacion() { return false; }

    @Override
    public boolean puedeAplicarBonificacion() { return false; }
}

