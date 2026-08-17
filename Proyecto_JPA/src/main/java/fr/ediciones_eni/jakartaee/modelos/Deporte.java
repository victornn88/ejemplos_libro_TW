package fr.ediciones_eni.jakartaee.modelos;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name="DEPORTES",
		uniqueConstraints = @UniqueConstraint(name="uq_deportes_nombre",columnNames="nombre")
)
public class Deporte implements Serializable {

	private static final long serialVersionUID = 1L;
	//VARIABLES MIEMBRO
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int identificador;
	@Column(length=45,nullable=false)
	private String nombre;
	@Column(name="numero_jugadores",nullable=false)
	private int numeroJugadores;
	@ManyToMany(mappedBy = "deportesPermitidos"/*, cascade = CascadeType.ALL*/)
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
		this.terrenosCompatibles=new ArrayList<Terreno>();
	}		
}
