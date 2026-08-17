package fr.ediciones_eni.jakartaee.modelos;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

import jakarta.validation.constraints.Size;
import jakarta.ws.rs.FormParam;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="deporte")
public class Deporte implements Serializable {

	private static final long serialVersionUID = 1L;
	//VARIABLES MIEMBRO
	private int identificador;
	@Size(min=2, max=30)
	@FormParam("nombre")
	private String nombre;
	@FormParam("numeroJugadores")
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
	@Override
	public int hashCode() {
		return Objects.hash(identificador, nombre, numeroJugadores, terrenosCompatibles);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Deporte otro = (Deporte) obj;
		return identificador == otro.identificador && Objects.equals(nombre, otro.nombre)
				&& numeroJugadores == otro.numeroJugadores
				&& Objects.equals(terrenosCompatibles, otro.terrenosCompatibles);
	}	
	
	
}
