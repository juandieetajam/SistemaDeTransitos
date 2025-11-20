package edu.ort.da.obligatorioda.dominio.bonificacion;

import edu.ort.da.obligatorioda.dominio.transito.Transito;
import edu.ort.da.obligatorioda.utils.FormaDeCalcularMonto;

public class PagaVeintePorCiento implements FormaDeCalcularMonto {
	
	//esta bonificacion hace que el usuario pague el 20% del monto total //FALTA SI ES UN DIA DE SEMANA
	@Override
	public double aplicarBonificacion(Transito transito, boolean esPrimerTransito) {
		if(transito.getFecha().getDayOfWeek().getValue() >= 1 && transito.getFecha().getDayOfWeek().getValue() <=5){
			return transito.getTarifa().getMontoTarifa() * 0.2;
		}
		return transito.getTarifa().getMontoTarifa();
	}
}
