package edu.ort.da.obligatorioda.dominio.usuario;

public class Suspendido extends EstadoPropietario {
 
    public Suspendido() {
        super("Suspendido");
    }

    @Override
    public boolean puedeRegistrarNotificacion() { return true; }

    @Override
    public boolean puedeIngresarAlSistema() { return true; }

    @Override
    public boolean puedeRealizarTransito() { return false; }

    @Override
    public boolean puedeAsignarBonificacion() { return false; }

    @Override
    public boolean puedeAplicarBonificacion() { return true; }
}

