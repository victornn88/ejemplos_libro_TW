package fr.ediciones_eni.jakartaee.managedbeans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import fr.ediciones_eni.jakartaee.modelos.Deporte;
import fr.ediciones_eni.jakartaee.modelos.Superficie;
import fr.ediciones_eni.jakartaee.modelos.Terreno;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named(value="deporteMB")
@RequestScoped()
public class DeporteManagedBean implements Serializable{

	private static final long serialVersionUID = 1L;

    private Deporte nuevoDeporte; 
    private List<Terreno> terrenos; 
    
    public Deporte getNuevoDeporte() { 
        return nuevoDeporte; 
    } 
    public void setNuevoDeporte(Deporte nuevoDeporte) { 
        this.nuevoDeporte = nuevoDeporte; 
    } 
 
    public List<Terreno> getTerrenos() { 
        return terrenos; 
    } 
    public void setTerrenos(List<Terreno> terrenos) { 
        this.terrenos = terrenos; 
    } 
     
    public DeporteManagedBean() { 
        this.nuevoDeporte=new Deporte(); 
        this.nuevoDeporte.setNombre("nuevo deporte"); 
        this.terrenos=new ArrayList<>(); 
        this.terrenos.add(new Terreno("T1", Superficie.HORMIGON)); 
        this.terrenos.add(new Terreno("T2", Superficie.PARQUET)); 
        this.terrenos.add(new Terreno("T3", Superficie.HORMIGON)); 
    }
    
    public String agregarDeporte() 
    { 
        //Tratamiento de negocio que permite añadir un deporte 
        //... 
        return "ok"; 
    }


}
