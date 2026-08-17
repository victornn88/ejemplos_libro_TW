package fr.ediciones_eni.jakartaee.modelos;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Embeddable
//@Entity
//@Table(name="DIRECCIONES")
public class Direccion implements Serializable {

	private static final long serialVersionUID = 1L;
	//VARIABLES MIEMBRO
	/*@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int identificador;*/
	@Column(length=255,nullable = false)
	private String calle;
	@Column(name="codigo_postal",nullable = false)
	private int codigoPostal;
	@Column(length=45,nullable = false)
	private String ciudad;
	//@OneToOne(mappedBy = "direccion")
	//private Cliente cliente;
	
	//ACCESORES/MUTADORES
	/*public int getIdentificador() {
		return identificador;
	}
	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}*/
	public String getCalle() {
		return calle;
	}
	public void setCalle(String calle) {
		this.calle = calle;
	}
	public int getCodigoPostal() {
		return codigoPostal;
	}
	public void setCodigoPostal(int codigoPostal) {
		this.codigoPostal = codigoPostal;
	}
	public String getCiudad() {
		return ciudad;
	}
	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}
	/*public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}*/
	//CONSTRUCTORES
	public Direccion() {

	}
	public Direccion(String calle, int codigoPostal, String ciudad) {
		super();
		this.setCalle(calle); 
		this.setCodigoPostal(codigoPostal);
		this.setCiudad(ciudad);
	}
	
}
