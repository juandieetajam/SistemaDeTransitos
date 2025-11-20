package edu.ort.da.obligatorioda.dominio.usuario;

public abstract class EstadoPropietario {

    private String nombreEstado;

    public EstadoPropietario(String nombreEstado) {
         this.nombreEstado = nombreEstado;
    }

    public abstract boolean puedeRegistrarNotificacion();
    public abstract boolean puedeIngresarAlSistema();
    public abstract boolean puedeRealizarTransito();
    public abstract boolean puedeAsignarBonificacion();
    public abstract boolean puedeAplicarBonificacion();

    public String getNombreEstado() {
        return nombreEstado;
    }
}