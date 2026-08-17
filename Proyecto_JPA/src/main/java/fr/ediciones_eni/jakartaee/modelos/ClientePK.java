package fr.ediciones_eni.jakartaee.modelos;

import java.io.Serializable;

public class ClientePK implements Serializable 
{ 
    private static final long serialVersionUID = 1L; 
 
    private String nombre; 
    private String apellido; 
     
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
     
    public ClientePK() { 
 
    } 
    public ClientePK(String nombre, String apellido) { 
        super(); 
        this.nombre = nombre; 
        this.apellido = apellido; 
    } 
    @Override 
    public int hashCode() { 
        return this.nombre.hashCode()+this.apellido.hashCode(); 
    } 
    @Override 
    public boolean equals(Object obj) { 
        boolean sonIguales=false; 
        if(obj!=null && obj instanceof ClientePK) 
        { 
            ClientePK otro = (ClientePK)obj; 
            sonIguales=this.getNombre().equals(otro.getNombre()) &&  this.getApellido().equals(otro.getApellido()); 
        } 
        return sonIguales; 
    } 
}

