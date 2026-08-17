package fr.ediciones_eni.jakartaee.modelos;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="TERRENOS")
public class Terreno implements Serializable {

	private static final long serialVersionUID = 1L;
	//VARIABLES MIEMBRO
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int identificador;
	private String codigo;
	@Enumerated(EnumType.STRING)
	@Column(length = 45)
	private Superficie superficie;
    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable( 
    name="TERRENOS_DEPORTES", 
    joinColumns=@JoinColumn(name="identificador_terreno",  
            foreignKey=@ForeignKey(name="FK_TERRENOS"),  
            nullable=false), 
    inverseJoinColumns=@JoinColumn(name="identificador_deporte", 
            foreignKey=@ForeignKey(name="FK_DEPORTES"), 
            nullable=false))     
    private List<Deporte> deportesPermitidos; 

	
	//ACCESORES/MUTADORES
	public int getIdentificador() {
		return identificador;
	}
	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public Superficie getSuperficie() {
		return superficie;
	}
	public void setSuperficie(Superficie superficie) {
		this.superficie = superficie;
	}
	
	public List<Deporte> getDeportesPermitidos() {
		return deportesPermitidos;
	}
	public void setDeportesPermitidos(List<Deporte> deportesPermitidos) {
		this.deportesPermitidos = deportesPermitidos;
	}
	//CONSTRUCTORES
	public Terreno() {
		super();
	}
	
	public Terreno(String codigo, Superficie superficie) {
		this();
		this.setCodigo(codigo);
		this.setSuperficie(superficie);
		this.deportesPermitidos=new ArrayList<Deporte>();
	}
	
}
