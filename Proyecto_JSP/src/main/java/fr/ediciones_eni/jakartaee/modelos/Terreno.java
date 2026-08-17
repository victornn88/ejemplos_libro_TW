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
	private List<Deporte> deportePermitidos;
	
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
	public List<Deporte> getDeportePermitidos() {
		return deportePermitidos;
	}
	public void setDeportePermitidos(List<Deporte> deportePermitidos) {
		this.deportePermitidos = deportePermitidos;
	}
	
	//CONSTRUCTORES
	public Terreno() {
		super();
		this.setDeportePermitidos(new ArrayList<>());
		
	}
	public Terreno(String codigo, Superficie superficie) {
		this();
		this.setCodigo(codigo);
		this.setSuperficie(superficie);
	}
	
}
