package edu.ort.da.obligatorioda.dominio.observer;

import java.util.ArrayList;
import java.util.Collection;

public abstract class ObservableAbstracto implements Observable {

	protected Collection<Observador> observadores = new ArrayList<>();;
	
	public void agregar(Observador o) {
		if (o != null && !observadores.contains(o)) {
			observadores.add(o);
		}
	}

	public void remover(Observador o) {
		observadores.remove(o);
	}

	public void avisar(Object evento) {
		for (Observador o : observadores) {
			o.actualizar(this, evento);
		}
	}


}
