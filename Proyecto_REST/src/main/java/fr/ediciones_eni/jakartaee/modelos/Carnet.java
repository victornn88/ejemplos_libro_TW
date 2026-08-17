package fr.ediciones_eni.jakartaee.modelos;

import java.io.Serializable;

public class Carnet implements Serializable {

	private static final long serialVersionUID = 1L;
	//VARIABLES MIEMBRO
	private Deporte deporte;
	private Cliente cliente;
	private int numeroEntradas;
	
	//ACCESORES/MUTADORES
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
	
	//CONSTRUCTORESEURS
	public Carnet() {
		
	}
	public Carnet(Deporte deporte, Cliente cliente, int numeroEntradas) {
		super();
		this.setDeporte(deporte);
		this.setCliente(cliente);
		this.setNumeroEntradas(numeroEntradas);
	}
	
	
}
