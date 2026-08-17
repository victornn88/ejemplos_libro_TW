package fr.ediciones_eni.jakartaee.modelos;

import java.io.Serializable;
import java.util.List;
import java.util.Set;

import jakarta.servlet.http.HttpSessionBindingEvent;
import jakarta.servlet.http.HttpSessionBindingListener;

public class Cliente  implements HttpSessionBindingListener, Serializable {

	private static final long serialVersionUID = 1L;
	//VARIABLES MEMBRES
	private int identificador;
	private String nombre;
	private String apellido;
	private Direccion direccion;
	private String email;
	private String contrasenia;
	private String idioma;
	private String tema;
	private List<Mensaje> mensajes;
	private Set<Carnet> carnets;
	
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
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public Direccion getDireccion() {
		return direccion;
	}
	public void setDireccion(Direccion direccion) {
		this.direccion = direccion;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getContrasenia() {
		return contrasenia;
	}
	public void setContrasenia(String contrasenia) {
		this.contrasenia = contrasenia;
	}
	public String getIdioma() {
		return idioma;
	}
	public void setIdioma(String idioma) {
		this.idioma = idioma;
	}
	public String getTema() {
		return tema;
	}
	public void setTema(String tema) {
		this.tema = tema;
	}
	public List<Mensaje> getMensajes() {
		return mensajes;
	}
	public void setMensajes(List<Mensaje> mensajes) {
		this.mensajes = mensajes;
	}
	public Set<Carnet> getCarnets() {
		return carnets;
	}
	public void setCarnets(Set<Carnet> carnets) {
		this.carnets = carnets;
	}
	
	//CONSTRUCTORES
	public Cliente() {
		
	}
	public Cliente(String nombre, String apellido, Direccion direccion, String email) {
		super();
		this.setNombre(nombre);
		this.setApellido(apellido);
		this.setDireccion(direccion);
		this.setEmail(email);
	}
	@Override
	public void valueBound(HttpSessionBindingEvent event) {
		System.out.println("Relación en una sesion");
	}
	@Override
	public void valueUnbound(HttpSessionBindingEvent event) {
		System.out.println("Eliminación de una sesión");
	}
	
}
