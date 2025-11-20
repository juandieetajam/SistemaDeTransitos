package edu.ort.da.obligatorioda.dominio.observer;

public interface Observable {

	void agregar(Observador o);

	void remover(Observador o);
}