package fr.ediciones_eni.jakartaee.modelos;

import java.io.Serializable;

import jakarta.persistence.Embeddable;

@Embeddable 
public class CarnetPKEmbedded implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private int idDeporte;
	private int idCliente;
	
	public int getIdDeporte() {
		return idDeporte;
	}

	public void setIdDeporte(int idDeporte) {
		this.idDeporte = idDeporte;
	}

	public int getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(int idCliente) {
		this.idCliente = idCliente;
	}
	
	public CarnetPKEmbedded() {

	}
	
	@Override
	public int hashCode() {
		return this.getIdCliente()+this.getIdDeporte();
	}
	
	@Override
	public boolean equals(Object obj) {
		boolean sonIguales=false;
		if(obj!=null && obj instanceof CarnetPKEmbedded)
		{
			CarnetPKEmbedded otro = (CarnetPKEmbedded)obj;
			sonIguales=this.getIdCliente()==otro.getIdCliente() &&
					  this.getIdDeporte()==otro.getIdDeporte();
		}
		return sonIguales;
	}

	
}