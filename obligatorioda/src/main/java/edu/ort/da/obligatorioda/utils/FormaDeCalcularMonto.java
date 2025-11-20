package edu.ort.da.obligatorioda.utils;

import edu.ort.da.obligatorioda.dominio.transito.Transito;

public interface FormaDeCalcularMonto {

	public abstract double aplicarBonificacion(Transito transito, boolean esPrimerTransito);

}
