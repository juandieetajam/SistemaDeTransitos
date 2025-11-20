package edu.ort.da.obligatorioda.dominio.bonificacion;

public class Exonerado extends Bonificacion{
	// Bonificación "Exonerado": no paga nada.
	public Exonerado() {
		super("Exonerado", new NoPaga());
	}
}
