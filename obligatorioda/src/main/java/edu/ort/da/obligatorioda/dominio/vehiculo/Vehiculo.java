package edu.ort.da.obligatorioda.dominio.vehiculo;

public class Vehiculo {
	private String modelo;
	private String matricula;
	private String color;
	private Categoria categoria;

	public Vehiculo(String matricula, String modelo, String color, Categoria categoria) {
		this.modelo = modelo;
		this.matricula = matricula;
		this.color = color;
		this.categoria = categoria;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public String getModelo() {
		return modelo;
	}

	public String getMatricula() {
		return matricula;
	}

	public String getColor() {
		return color;
	}
}
