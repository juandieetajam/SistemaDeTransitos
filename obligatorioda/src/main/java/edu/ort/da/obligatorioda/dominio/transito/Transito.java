package edu.ort.da.obligatorioda.dominio.transito;

import java.time.LocalDateTime;

import edu.ort.da.obligatorioda.dominio.bonificacion.BonificacionPuesto;
import edu.ort.da.obligatorioda.dominio.puesto.Puesto;
import edu.ort.da.obligatorioda.dominio.puesto.Tarifa;
import edu.ort.da.obligatorioda.dominio.usuario.Propietario;
import edu.ort.da.obligatorioda.dominio.vehiculo.Vehiculo;

public class Transito {

	private double montoTotal; // Monto total luego de aplicado todas las bonificaciones necesarias
	private LocalDateTime fecha;
	private double montoBonificacion; // Monto total de bonificaciones aplicadas

	private Propietario propietario;
	private Vehiculo vehiculo;
	private Puesto puesto;
	private Tarifa tarifaAsignada; 
	private BonificacionPuesto bonificacionPuesto;

	public Transito(Propietario propietario, Vehiculo vehiculo, Puesto puesto, Tarifa tarifaAsignada, LocalDateTime fecha) {
		this.fecha = fecha;
		this.propietario = propietario;
		this.vehiculo = vehiculo;
		this.puesto = puesto;

		this.montoTotal = 0.0; 
		this.montoBonificacion = 0.0; 
		this.tarifaAsignada = tarifaAsignada; 
		this.bonificacionPuesto = null;
	}

	public double getMontoTotal() { return montoTotal; }
	public LocalDateTime getFecha() { return fecha; }
	public double getMontoBonificacion() { return montoBonificacion; }

	public Propietario getPropietario() { return propietario; }	
	public Vehiculo getVehiculo() { return vehiculo; }
	public Puesto getPuesto() { return puesto; }
	public Tarifa getTarifa() { return tarifaAsignada; }
	public Tarifa getTarifaAsignada() {	return tarifaAsignada; }	
	public BonificacionPuesto getBonificacionPuesto() { return bonificacionPuesto; }
	

	public boolean ocurrioEn(Puesto puesto, LocalDateTime fecha) {
    return this.getPuesto().equals(puesto) && this.getFecha().toLocalDate().isEqual(fecha.toLocalDate());
	}

	public void calcularPrecioFinal(boolean esPrimerTransito) {
		if(propietario.puedeAplicarBonificacion()){
			bonificacionPuesto = propietario.getBonificacionPorPuesto(puesto);
			if(bonificacionPuesto != null){
				montoTotal = propietario.getBonificacionPorPuesto(puesto).getBonificacion().aplicarBonificacion(this, esPrimerTransito);
				montoBonificacion = tarifaAsignada.getMontoTarifa() - montoTotal;
			} else {
				montoTotal = tarifaAsignada.getMontoTarifa();
			}			
		} else {
			montoTotal = tarifaAsignada.getMontoTarifa();
		}
		propietario.actualizarSaldo(montoTotal);
	}
}