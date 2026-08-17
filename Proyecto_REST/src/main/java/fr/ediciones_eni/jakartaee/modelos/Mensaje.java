package fr.ediciones_eni.jakartaee.modelos;

import java.io.Serializable;
import java.util.Date;

public class Mensaje implements Serializable {

	private static final long serialVersionUID = 1L;
	//VARIABLES MIEMBRO
	private int identificador;
	private String mensaje;
	private Date fechaEscritura;
	
	//ACCESORES/MUTADORES
	public int getIdentificador() {
		return identificador;
	}
	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}
	public String getMensaje() {
		return mensaje;
	}
	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}
	public Date getFechaEscritura() {
		return fechaEscritura;
	}
	public void setFechaEscritura(Date fechaEscritura) {
		this.fechaEscritura = fechaEscritura;
	}
	
	//CONSTRUCTORES
	public Mensaje() {

	}
	public Mensaje(String mensaje, Date fechaEscritura) {
		super();
		this.setMensaje(mensaje);
		this.setFechaEscritura(fechaEscritura);
	}
	
}
