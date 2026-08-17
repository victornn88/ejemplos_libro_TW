package fr.ediciones_eni.jakartaee.modelos;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name="MENSAJES")
public class Mensaje implements Serializable {

	private static final long serialVersionUID = 1L;
	//VARIABLES MIEMBRO
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int identificador;
	@Column(length=45,nullable = false)
	private String mensaje;
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "fecha_escritura")
	private Date fechaEscritura;
    /*@ManyToOne 
    @JoinColumn( 
        name="identificador_cliente", 
        foreignKey=@ForeignKey(name="FK_MENSAJES_CLIENTES")) 
    private Cliente cliente; */

	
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
	
	/*public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}*/
	//CONSTRUCTORES
	public Mensaje() {

	}
	public Mensaje(String mensaje, Date fechaEscritura) {
		super();
		this.setMensaje(mensaje);
		this.setFechaEscritura(fechaEscritura);
	}
	
}
