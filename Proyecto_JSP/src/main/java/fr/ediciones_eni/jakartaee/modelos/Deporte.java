package fr.ediciones_eni.jakartaee.modelos;

import java.io.Serializable;
import java.util.List;

public class Deporte implements Serializable {

	private static final long serialVersionUID = 1L;
	//VARIABLES MIEMBRO
	private int identificador;
	private String nombre;
	private int numeroJugadores;
	private List<Terreno> terrenosCompatibles;

	//ACCESORES/MUTADORES
	public int getIdentificador() {
		return identificador;
	}
	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}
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
	public List<Terreno> getTerrenosCompatibles() {
		return terrenosCompatibles;
	}
	public void setTerrenosCompatibles(List<Terreno> terrenosCompatibles) {
		this.terrenosCompatibles = terrenosCompatibles;
	}
	
	//CONSTRUCTORES
	public Deporte() {
		
	}
	public Deporte(String nombre) {
		super();
		this.setNombre(nombre);
	}
	public Deporte(String nombre, int numeroJugadores) {
		super();
		this.setNombre(nombre);
		this.setNumeroJugadores(numeroJugadores);
	}	
}
