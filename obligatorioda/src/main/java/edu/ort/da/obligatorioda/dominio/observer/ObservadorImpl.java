package edu.ort.da.obligatorioda.dominio.observer;

public class ObservadorImpl extends ObservableAbstracto {

    public void avisarEvento(Observable origen, Object evento) {
        for (Observador o : observadores) {
			o.actualizar(origen, evento);
		}
    }

}