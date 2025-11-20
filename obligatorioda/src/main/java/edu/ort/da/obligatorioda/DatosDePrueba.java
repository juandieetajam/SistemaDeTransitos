package edu.ort.da.obligatorioda;

import java.time.LocalDateTime;

import edu.ort.da.obligatorioda.Exceptions.PeajeException;
import edu.ort.da.obligatorioda.dominio.puesto.Puesto;
import edu.ort.da.obligatorioda.dominio.puesto.Tarifa;
import edu.ort.da.obligatorioda.dominio.bonificacion.BonificacionPuesto;
import edu.ort.da.obligatorioda.dominio.bonificacion.Exonerado;
import edu.ort.da.obligatorioda.dominio.bonificacion.Frecuente;
import edu.ort.da.obligatorioda.dominio.bonificacion.Trabajador;
import edu.ort.da.obligatorioda.dominio.usuario.Administrador;
import edu.ort.da.obligatorioda.dominio.usuario.Deshabilitado;
import edu.ort.da.obligatorioda.dominio.usuario.Propietario;
import edu.ort.da.obligatorioda.dominio.usuario.Habilitado;
import edu.ort.da.obligatorioda.dominio.usuario.Penalizado;
import edu.ort.da.obligatorioda.dominio.usuario.Suspendido;
import edu.ort.da.obligatorioda.dominio.vehiculo.Categoria;
import edu.ort.da.obligatorioda.dominio.vehiculo.Vehiculo;
import edu.ort.da.obligatorioda.servicio.Fachada;

public class DatosDePrueba {
    public static void cargarDatosDePrueba() throws PeajeException {

        // Precarga de estados
        Habilitado habilitado = new Habilitado();
        Deshabilitado deshabilitado = new Deshabilitado();
        Penalizado penalizado = new Penalizado();
        Suspendido suspendido = new Suspendido();

        Fachada.getInstancia().addEstado(habilitado);
        Fachada.getInstancia().addEstado(deshabilitado);
        Fachada.getInstancia().addEstado(penalizado);
        Fachada.getInstancia().addEstado(suspendido);

        // Precarga de bonificaciones
        Exonerado exonerado = new Exonerado();
        Frecuente frecuente = new Frecuente();
        Trabajador trabajador = new Trabajador();

        Fachada.getInstancia().addBonificacion(exonerado);
        Fachada.getInstancia().addBonificacion(frecuente);
        Fachada.getInstancia().addBonificacion(trabajador);

        // Precarga de categorias
        Categoria catAuto = new Categoria("Auto");
        Categoria catCamion = new Categoria("Camion");
        Categoria catMoto = new Categoria("Moto");

        // Precarga de tarifas
        Tarifa tarifa1 = new Tarifa(100.0, catMoto);
        Tarifa tarifa2 = new Tarifa(150.0, catAuto);
        Tarifa tarifa3 = new Tarifa(200.0, catCamion);

        // Precarga de puestos
        Puesto puesto1 = new Puesto("Puesto 1");
        puesto1.addTarifa(tarifa1);
        puesto1.addTarifa(tarifa2);
        puesto1.addTarifa(tarifa3);
    
        Puesto puesto2 = new Puesto("Puesto 2");
        puesto2.addTarifa(tarifa1);
        puesto2.addTarifa(tarifa2);
        puesto2.addTarifa(tarifa3);
        
        Puesto puesto3 = new Puesto("Puesto 3");
        puesto3.addTarifa(tarifa1);
        puesto3.addTarifa(tarifa2);
        puesto3.addTarifa(tarifa3);

        Puesto puesto4 = new Puesto("Puesto 4");
        puesto4.addTarifa(tarifa1);
        puesto4.addTarifa(tarifa2);
        puesto4.addTarifa(tarifa3);
        
        Fachada.getInstancia().addPuesto(puesto1);
        Fachada.getInstancia().addPuesto(puesto2);
        Fachada.getInstancia().addPuesto(puesto3);
        Fachada.getInstancia().addPuesto(puesto4);

        // Precarga de Vehiculos
        Vehiculo v1 = new Vehiculo("ABC123", "Toyota", "azul", catAuto);
        Vehiculo v2 = new Vehiculo("DEF456", "Honda", "rojo", catMoto);
        Vehiculo v3 = new Vehiculo("RBA5656", "SCANIA", "negro", catCamion);
        Vehiculo v4 = new Vehiculo("FTP4321", "Fiat", "blanco", catAuto);
        Vehiculo v5 = new Vehiculo("SBA", "BMW", "negro", catAuto);
        Vehiculo v6 = new Vehiculo("SBA", "BMW", "negro", catMoto);
        
        Fachada.getInstancia().addVehiculo(v1);
        Fachada.getInstancia().addVehiculo(v2);
        Fachada.getInstancia().addVehiculo(v3);
        Fachada.getInstancia().addVehiculo(v4);

        //Precarga de usuarios propietarios
        Propietario propLetra = new Propietario("23456789", "123", "Usuario Propietario", 500, habilitado);
        Propietario prop1 = new Propietario("54388404", "123", "Juan Diego Tajam", 5000.0, habilitado);
        Propietario prop2 = new Propietario("51021045", "123", "Gaston Malutin", 700, habilitado);
        Fachada.getInstancia().addUsuario(propLetra);
        Fachada.getInstancia().addUsuario(prop1);
        Fachada.getInstancia().addUsuario(prop2);
        
        // Precarga de administradores
        Administrador admin = new Administrador("12345678", "123", "admin");
        Administrador admin2 = new Administrador("87654321", "123", "Segundo Admin");
        Fachada.getInstancia().addUsuario(admin);
        Fachada.getInstancia().addUsuario(admin2);

        // Precarga bonificaciones a puestos
        BonificacionPuesto bp1 = new BonificacionPuesto(puesto1, exonerado);
        BonificacionPuesto bp2 = new BonificacionPuesto(puesto3, frecuente);
        BonificacionPuesto bp3 = new BonificacionPuesto(puesto2, trabajador);
        BonificacionPuesto bp4 = new BonificacionPuesto(puesto2, trabajador);

        //Asignaciones a propietarios
        //propLetra
        propLetra.addVehiculo(v1);
        propLetra.addVehiculo(v2);
        propLetra.addBonificacionPuesto(bp1);
        propLetra.addBonificacionPuesto(bp4);
        
        Fachada.getInstancia().emularTransito(v1, propLetra, puesto1, tarifa2, LocalDateTime.now());

        //prop1
        prop1.addVehiculo(v3);
        prop1.addVehiculo(v5);
        prop1.addBonificacionPuesto(bp2);
        prop1.setEstadoPropietario(penalizado);

        Fachada.getInstancia().emularTransito(v3, prop1, puesto2, tarifa3, LocalDateTime.now());
        
        //prop2        
        prop2.addVehiculo(v4);
        prop2.addVehiculo(v6);
        prop2.addBonificacionPuesto(bp3);
    }
}
