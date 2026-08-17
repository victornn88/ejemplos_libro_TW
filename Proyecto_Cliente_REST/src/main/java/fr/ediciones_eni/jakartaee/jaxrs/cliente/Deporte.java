package fr.ediciones_eni.jakartaee.jaxrs.cliente;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;



public class Deporte implements Serializable{
	private int identificador;
	private String nombre;
	private int numeroJugadores;
	private List<Terreno> terrenosCompatibles;
	
	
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
	public Deporte() {
		// TODO Auto-generated constructor stub
	}
	public Deporte(String nombre, int numeroJugadores) {
		super();
		this.nombre = nombre;
		this.numeroJugadores = numeroJugadores;
	}
	@Override
	public int hashCode() {
		return Objects.hash(nombre, numeroJugadores);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Deporte other = (Deporte) obj;
		return Objects.equals(nombre, other.nombre) && numeroJugadores == other.numeroJugadores;
	}
	@Override
	public String toString() {
		return "Deporte [identificador=" + identificador + ", nombre=" + nombre + ", numeroJugadores=" + numeroJugadores + "]";
	}
	
}
