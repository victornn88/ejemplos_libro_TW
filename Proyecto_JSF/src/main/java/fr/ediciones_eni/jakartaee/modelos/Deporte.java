package fr.ediciones_eni.jakartaee.modelos;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Deporte implements Serializable {

	private static final long serialVersionUID = 1L;
	//VARIABLES MIEMBRO
	private int identificador;
	//@NotNull(mensaje = "El nombre del deporte es obligatorio")
	//Validación sin el validador ObligatorioValidator
	private String nombre;
	@NotNull(mensaje = "El número de jugadores del deporte es obligatorio")
	//@Min(value = 1, mensaje="El número de jugadores debe estar comprendido entre 1 y 10")
	//@Max(value = 10, mensaje="El número de jugadores debe estar comprendido entre 1 y 10")
	@Min(value = 1, mensaje="{deporte.error.numeroJugadores}")
	@Max(value = 10, mensaje="{deporte.error.numeroJugadores}")
	private int numeroJugadores;
	@Size(min = 1, mensaje = "Se debe seleccionar al menos un terreno de juego")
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
		//this.terrenosCompatibles=new ArrayList<Terreno>();
	}
	public Deporte(String nombre) {
		this();
		this.setNombre(nombre);
	}
	public Deporte(String nombre, int numeroJugadores) {
		this(nombre);
		this.setNumeroJugadores(numeroJugadores);
	}	
}
