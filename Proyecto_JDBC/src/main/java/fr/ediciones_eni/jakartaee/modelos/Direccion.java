package fr.ediciones_eni.jakartaee.modelos;

import java.io.Serializable;

public class Direccion implements Serializable {

	private static final long serialVersionUID = 1L;
	//VARIABLES MIEMBRO
	private String calle;
	private int codigoPostal;
	private String ciudad;
	
	//ACCESORES/MUTADORES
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
