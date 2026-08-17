package fr.ediciones_eni.jakartaee.modelos;

import java.io.Serializable;
import java.util.Objects;

public class CarnetPK implements Serializable{ 
    private static final long serialVersionUID = 1L; 
     
    private int deporte; 
    private int cliente; 
     
    public int getDeporte() { 
        return deporte; 
    } 
    public void setDeporte(int deporte) { 
        this.deporte = deporte; 
    } 
    public int getCliente() { 
        return cliente; 
    } 
    public void setcliente(int cliente) { 
        this.cliente = cliente; 
    } 
     
    public CarnetPK() { 
 
    }
	@Override
	public int hashCode() {
		return Objects.hash(cliente, deporte);
	}
	@Override
	public boolean equals(Object obj) {
		boolean sonIguales=false;
		if(obj!=null && obj instanceof CarnetPK)
		{
			CarnetPK otro = (CarnetPK)obj;
			sonIguales=this.getCliente()==otro.getCliente() &&
					  this.getDeporte()==otro.getDeporte();
		}
		return sonIguales;
	} 
     
    
}
