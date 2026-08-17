package fr.ediciones_eni.jakartaee.websocket.beans;

public class Deporte 
{
	private String nombre;
	private int numeroJugadores;

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getNumeroJugadores() {
		return numeroJugadores;
	}

	public void setNumeroJugadores(int numeroJugadores) {
		this.numeroJugadores = numeroJugadores;
	}

	public Deporte(String nombre) {
		super();
		this.nombre = nombre;
	}
	
	public Deporte(String nombre, int numeroJugadores) {
		super();
		this.nombre = nombre;
		this.numeroJugadores=numeroJugadores;
	}
	
	public Deporte() {
		
	}
	
	
}
