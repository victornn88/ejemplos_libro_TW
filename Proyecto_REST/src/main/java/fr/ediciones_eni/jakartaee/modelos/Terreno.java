package fr.ediciones_eni.jakartaee.modelos;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Terreno implements Serializable {

	private static final long serialVersionUID = 1L;
	//VARIABLES MIEMBRO
	private int identificador;
	private String codigo;
	private Superficie superficie;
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
		this.setDeportesPermitidos(new ArrayList<>());
		
	}
	public Terreno(String codigo, Superficie superficie) {
		this();
		this.setCodigo(codigo);
		this.setSuperficie(superficie);
	}
	

	
}