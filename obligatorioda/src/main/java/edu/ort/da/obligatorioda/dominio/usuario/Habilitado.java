package edu.ort.da.obligatorioda.dominio.usuario;

public class Habilitado extends EstadoPropietario {

    public Habilitado() {
        super( "Habilitado");
    }

    @Override
    public boolean puedeRegistrarNotificacion() { return true; }

    @Override
    public boolean puedeIngresarAlSistema() { return true; }

    @Override
    public boolean puedeRealizarTransito() { return true; }

    @Override
    public boolean puedeAsignarBonificacion() { return true; }

    @Override
    public boolean puedeAplicarBonificacion() { return true; }
}
