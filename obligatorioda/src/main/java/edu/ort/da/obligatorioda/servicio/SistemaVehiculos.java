package edu.ort.da.obligatorioda.servicio;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import edu.ort.da.obligatorioda.Exceptions.PeajeException;
import edu.ort.da.obligatorioda.dominio.vehiculo.Vehiculo;

public class SistemaVehiculos {

    private Collection<Vehiculo> vehiculos;

    public SistemaVehiculos() {
        this.vehiculos = new ArrayList<>();
    }

    public void addVehiculo(Vehiculo vehiculo) {
        if (vehiculo != null) {
            vehiculos.add(vehiculo);
        }
    }

    public List<Vehiculo> getVehiculos() {
        return new ArrayList<>(vehiculos);
    }

    public Vehiculo getVehiculoPorMatricula(String matricula) throws PeajeException {
        for (Vehiculo v : this.getVehiculos()) {
            if (v.getMatricula().equalsIgnoreCase(matricula)) {
                return v;
            }
        }
        throw new PeajeException("No existe el vehículo");
    }

}