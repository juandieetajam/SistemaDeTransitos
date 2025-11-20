package edu.ort.da.obligatorioda.dominio.usuario;

public abstract class Usuario {
    private String cedula;
    private String password;
    private String nombreCompleto;

    public Usuario(String cedula, String password, String nombreCompleto) {
        this.cedula = cedula;
        this.password = password;
        this.nombreCompleto = nombreCompleto;
    }

    public String getCedula() {
        return cedula;
    }

    public String getPassword() {
        return password;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    //No es necesario el toString, se arma en el controlador
    @Override
    public String toString() {
        return "Usuario{" +
                "cedula='" + cedula + '\'' +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                '}';
    }

    public boolean sonCredencialesValidasUsuario(String cedula, String password) {
        return this.cedula.equals(cedula) && this.password.equals(password);
    }

    public boolean esPasswordCorrecto(String password) {
        return this.password.equals(password);
    }
}