package fr.ediciones_eni.jakartaee.modelos;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name="CARNETS")
@IdClass(CarnetPK.class)
public class Carnet implements Serializable {

	private static final long serialVersionUID = 1L;
	//VARIABLES MIEMBRO
	/*@EmbeddedId
	private CarnetPKEmbedded carnetPKEmbedded;*/
	
	@Id
	//@MapsId("idDeporte")
	@ManyToOne
	@JoinColumn(name="identificador_deporte",
				foreignKey = @ForeignKey(name="FK_CARNETS_DEPORTES"))	
	private Deporte deporte;
	
	@Id
	//@MapsId("idCliente")
	@ManyToOne
	@JoinColumn(name="identificador_cliente",
				foreignKey = @ForeignKey(name="FK_CARNETS_CLIENTES"))	
	private Cliente cliente;
	@Column(name="numero_entradas",nullable=false)
	private int numeroEntradas;
	
	//ACCESORES/MUTADORES
	/*public CarnetPKEmbedded getCarnetPKEmbedded() { 
        return carnetPKEmbedded; 
    } 
    private void setCarnetPKEmbedded(CarnetPKEmbedded carnetPKEmbedded) { 
        this.carnetPKEmbedded = carnetPKEmbedded; 
    }*/
	public Deporte getDeporte() {
		return deporte;
	}
	public void setDeporte(Deporte deporte) {
		this.deporte = deporte;
	}
	public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	public int getNumeroEntradas() {
		return numeroEntradas;
	}
	public void setNumeroEntradas(int numeroEntradas) {
		this.numeroEntradas = numeroEntradas;
	}
	
	//CONSTRUCTORES
	public Carnet() {
		//this.carnetPKEmbedded=new CarnetPKEmbedded(); 
	}
	public Carnet(Deporte deporte, Cliente cliente, int numeroEntradas) {
		super();
		this.setDeporte(deporte);
		this.setCliente(cliente);
		this.setNumeroEntradas(numeroEntradas);
	}
	
	
}
