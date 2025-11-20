package edu.ort.da.obligatorioda.dominio.bonificacion;

public class Trabajador extends Bonificacion {

	//Bonificación "Trabajador": paga solo el 20% del monto total.
	public Trabajador() {
		super("Trabajador", new PagaVeintePorCiento());
	}
}
