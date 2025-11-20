package edu.ort.da.obligatorioda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import edu.ort.da.obligatorioda.Exceptions.PeajeException;

@SpringBootApplication
public class ObligatoriodaApplication {

	// http://localhost:8080/
	public static void main(String[] args) throws PeajeException {
		DatosDePrueba.cargarDatosDePrueba();
		SpringApplication.run(ObligatoriodaApplication.class, args);
	}
}
