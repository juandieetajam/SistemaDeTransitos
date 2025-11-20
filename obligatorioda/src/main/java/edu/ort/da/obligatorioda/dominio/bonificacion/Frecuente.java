package edu.ort.da.obligatorioda.dominio.bonificacion;

public class Frecuente extends Bonificacion{

	//Bonificación "Frecuente": paga la mitad a partir del segundo tránsito del día.
	public Frecuente() {
		super("Frecuente", new PagaMitad());
	}
}
