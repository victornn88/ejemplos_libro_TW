package fr.ediciones_eni.jakartaee.jaxrs.services;

import java.util.ArrayList;
import java.util.List;

import fr.ediciones_eni.jakartaee.jaxrs.filters.TraceExport;
import fr.ediciones_eni.jakartaee.modelos.Deporte;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.GenericEntity;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/DeportesTest") 
public class GestionDeportesTest { 
     
    /*@GET 
    public String getDeportes() 
    { 
        return "Tenis,Squash,Padel,Badminton"; 
    } */
     
    @Path("/{id : \\d+}") 
    @GET 
    public String getDeporte(@PathParam("id") int id) 
    { 
        return "El deporte de id " + id + " es el badminton"; 
    } 
     
    /*@POST 
    public String agregarDeporte(@BeanParam Deporte deporte) 
    { 
        return "Nombre: " + deporte.getNombre() + ", Número de jugadores: " + deporte.getNumeroJugadores(); 
    } */
    
    @POST 
    @Consumes(MediaType.APPLICATION_JSON)
    public String agregarDeporte(Deporte deporte) 
    { 
    	return "Nombre: " + deporte.getNombre() + ", Número de jugadores: " + deporte.getNumeroJugadores(); 
    }
    
    @GET 
    @Produces(MediaType.APPLICATION_JSON) 
    public Response getDeportesJSON() 
    { 
        List<Deporte> deportes = /*null;*/new ArrayList<Deporte>(); 
        deportes.add(new Deporte("Tenis",2)); 
        deportes.add(new Deporte("Squash",2)); 
        deportes.add(new Deporte("Padel",4)); 
        deportes.add(new Deporte("Badminton",2)); 
         
        GenericEntity<List<Deporte>> resultado = new GenericEntity<List<Deporte>>(deportes){}; 
         
        return Response 
                .ok()
                .header("Access-Control-Allow-Origin", "*")
                .entity(resultado) 
                .build(); 
    }
    
    
}