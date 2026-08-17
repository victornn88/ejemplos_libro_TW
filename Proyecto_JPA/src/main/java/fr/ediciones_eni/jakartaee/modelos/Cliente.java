package fr.ediciones_eni.jakartaee.modelos;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.OrderBy;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.SecondaryTable;
import jakarta.persistence.Table;
import jakarta.servlet.http.HttpSessionBindingEvent;
import jakarta.servlet.http.HttpSessionBindingListener;

@Entity
@Table(name="CLIENTES")
//@IdClass(ClientPK.class) //para clave compuesta con el nombre et el apellido
@SecondaryTable(name="PREFERENCIAS",
				pkJoinColumns = @PrimaryKeyJoinColumn(name="identificador_cliente"),
				//pkJoinColumns = {@PrimaryKeyJoinColumn(name="nombre"),@PrimaryKeyJoinColumn(name="apellido")}, //para clava compuesta con el nombre y el apellido
				foreignKey = @ForeignKey(name="FK_PREFERENCIAS_CLIENTES"))
@NamedQueries({ 
    @NamedQuery(name="Cliente.selectAll",query="SELECT c FROM Cliente c"), 
    @NamedQuery(name="Cliente.selectByName",query="SELECT c FROM Cliente c WHERE c.nombre=:nombre")}) 

public class Cliente  implements Serializable {

	private static final long serialVersionUID = 1L;
	//VARIABLES MIEMBRO
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int identificador;
	//@Id//para formar parte de una clave compuesta con el apellido
	@Column(length=45,nullable=false)
	private String nombre;
	//@Id//para formar parte de una clave compuesta con el nombre
	@Column(length=45)
	private String apellido;
	@Column(length=100,nullable = false)
	private String email;
	@Column(name="contrasenia",length=100,nullable = false)
	private String contrasenia;
	@Column(length=45,table="preferencias")
	private String idioma;
	@Column(length=45,table="preferencias")
	private String tema;
	//@OneToOne
	//@JoinColumn(name="direccion",foreignKey = @ForeignKey(name="FK_CLIENTS_ADRESSES"))
	private Direccion direccion;
    
	@OneToMany(cascade = CascadeType.ALL, fetch=FetchType.EAGER)
    @JoinColumn( 
        name="identificador_cliente", 
        foreignKey=@ForeignKey(name="FK_MENSAJES_CLIENTES"), 
        nullable = false,
        updatable = false)
	@OrderBy(value = "fechaEscritura")
	//@MapKey
	private List<Mensaje> mensajes;
	//private Map<Integer, Mensaje> mensajes;
	
	@OneToMany(mappedBy = "cliente")
	private Set<Carnet> carnets;
	
	@ElementCollection(fetch=FetchType.LAZY) 
	@CollectionTable(name="VISITAS", 
	        joinColumns=@JoinColumn(name="identificador_cliente"), 
	        foreignKey=@ForeignKey(name="FK_VISITAS_CLIENTES")) 
	private List<Date> fechasVisitas;

	
	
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
	
	public Direccion getDireccion() {
		return direccion;
	}

	public void setDireccion(Direccion direccion) {
		this.direccion = direccion;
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
	
	public List<Date> getFechasVisitas() {
		return fechasVisitas;
	}

	public void setFechasVisita(List<Date> fechasVisitas) {
		this.fechasVisitas = fechasVisitas;
	}


	//CONSTRUCTORES
	public Cliente() {
		this.mensajes=new ArrayList<>();
	}

	public Cliente(String nombre, String apellido, Direccion direccion, String email, String contrasenia) {
		super();
		this.setNombre(nombre);
		this.setApellido(apellido);
		this.setDireccion(direccion);
		this.setEmail(email);
		this.setContrasenia(contrasenia);
		this.mensajes=new ArrayList<>();
		this.fechasVisitas=new ArrayList<>();
	}

	

	
}
