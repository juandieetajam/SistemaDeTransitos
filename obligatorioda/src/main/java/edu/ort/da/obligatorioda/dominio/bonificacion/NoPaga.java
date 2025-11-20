package edu.ort.da.obligatorioda.dominio.bonificacion;

import edu.ort.da.obligatorioda.dominio.transito.Transito;
import edu.ort.da.obligatorioda.utils.FormaDeCalcularMonto;

public class NoPaga implements FormaDeCalcularMonto {

	@Override
    public double aplicarBonificacion(Transito transito, boolean esPrimerTransito) {
        return 0;
    }

}
