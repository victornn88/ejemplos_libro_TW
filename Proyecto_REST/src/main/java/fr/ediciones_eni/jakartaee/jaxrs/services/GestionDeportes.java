package fr.ediciones_eni.jakartaee.jaxrs.services;

import java.util.ArrayList;
import java.util.List;

import fr.ediciones_eni.jakartaee.jaxrs.filters.TraceExport;
import fr.ediciones_eni.jakartaee.modelos.Deporte;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.CookieParam;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Cookie;
import jakarta.ws.rs.core.GenericEntity;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo; 

@Path("/Deportes") 
public class GestionDeportes { 
 
     
    /*@GET 
    public String getDeportes(@QueryParam("orden") String orden) 
    { 
        if("asc".equalsIgnoreCase(orden)) 
        { 
            return "Badminton,Padel,Squash,Tenis"; 
        } 
        else 
        { 
            return "Tenis,Squash,Padel,Badminton"; 
        } 
    }*/
	
	@Path("/{id : \\d+}") 
    @GET 
    public String getDeporte(@PathParam("id") int id) 
    { 
        return "El deporte de id " + id + " es el badminton"; 
    } 
    
    @Path("/Consultas") 
    @GET 
    public String getDeportesYaConsultado(@CookieParam("deportesConsultas") String deportesConsultas) 
    { 
        return deportesConsultas; 
    } 
    /*@Path("/Consultas") 
    @GET 
    public String getDeportesYaConsultado(@CookieParam("deportesConsultas") Cookie deportesConsultas) 
    { 
        return deportesConsultas!=null?deportesConsultas.getValue() :null;
    } */

    @Path("/RespuestaAdaptada") 
    @GET 
    public String getDeportesRespuestaAdaptada(@HeaderParam("User-Agent") String userAgent) 
    { 
        if(userAgent.contains("Firefox")) 
        { 
            return "Esta es la lista para el navegador Firefox: BADMINTON, SQUASH, PADEL, TENIS"; 
        } 
        return "Esta es la lista para el resto de navegadores: Badminton,Padel,Squash,Tenis"; 
    }
    
    public void unMetodo(@Context UriInfo uri, @Context HttpHeaders httpHeaders) 
	{ 
    	//
	}
    
    /*@GET 
    public Response getDeportes() 
    { 
        return Response.status(200) 
                .encoding("UTF-8") 
                .entity("Tenis,Squash,Padel,Badminton") 
                .build();     
    }*/
    
    @GET 
    public GenericEntity<List<String>> getDeportes() 
    { 
        List<String> listaDeporte= new ArrayList<String>(); 
        listaDeporte.add("Futbol"); 
        listaDeporte.add("Squash"); 
        listaDeporte.add("Padel"); 
        listaDeporte.add("Badminton"); 
        GenericEntity<List<String>> resultado = new GenericEntity<List<String>>(listaDeporte) {};         
        return resultado;     
    }
    
    @GET 
    @Path("/ExportCSV") 
    @TraceExport
    public Response getDeportesCSV() 
    { 
        List<Deporte> deportes = new ArrayList<Deporte>(); 
        deportes.add(new Deporte("Tenis",2)); 
        deportes.add(new Deporte("Squash",2)); 
        deportes.add(new Deporte("Padel",4)); 
        deportes.add(new Deporte("Badminton",2)); 
        
        GenericEntity<List<Deporte>> resultado = new GenericEntity<List<Deporte>>(deportes) {};
        
        return Response 
                .ok() 
                .entity(resultado) 
                .build(); 
    }
    
    @GET 
    @Path("/ExportXML") 
    @Produces(MediaType.APPLICATION_XML) 
    @TraceExport
    public Response getDeportesXML() 
    { 
        List<Deporte> deportes = new ArrayList<Deporte>(); 
        deportes.add(new Deporte("Tenis",2)); 
        deportes.add(new Deporte("Squash",2)); 
        deportes.add(new Deporte("Padel",4)); 
        deportes.add(new Deporte("Badminton",2)); 
         
        GenericEntity<List<Deporte>> resultado = new GenericEntity<List<Deporte>>(deportes){}; 
         
        return Response 
                .ok() 
                .entity(resultado) 
                .build(); 
    }

    @GET 
    @Path("/ExportJSON") 
    @Produces(MediaType.APPLICATION_JSON) 
    @TraceExport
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
                .entity(resultado) 
                .build(); 
    }



    
    /*@POST 
    public String agregarDeporte( 
                @FormParam("nombre") String nombre,  
                @FormParam("numeroJugadores") int numeroJugadores) 
    { 
        return "Nombre: " + nombre + ", " + 
               "Número de jugadores: " + numeroJugadores; 
    }*/
    
    /*@POST 
    public String agregarDeporte(@BeanParam Deporte deporte) 
    { 
        return "Nombre: " + deporte.getNombre() + ", " + 
               "Número de jugadores: " + deporte.getNumeroJugadores(); 
    }*/
    
    /*@POST 
    public String agregarDeporte( 
            @Size(min=2, max=30) @FormParam("nombre") String nombre,  
            @FormParam("numeroJugadores") int numeroJugadores) 
    { 
        return "Nombre: " + nombre + ", " + 
               "Número de jugadores: " + numeroJugadores; 
    }*/
    
    /*@POST 
    public @NotNull String agregarDeporte( 
            @Size(min=2, max=30) @FormParam("nombre") String nombre,  
            @FormParam("numeroJugadores") int numeroJugadores) 
    { 
    	String retorno = null; 
        if(numeroJugadores>0) 
        { 
            retorno = "Nombre: "+ nombre +", "+ 
                     "Número de jugadores: "+ numeroJugadores; 
        } 
        return retorno;

    }*/
    
    @POST 
    public String agregarDeporte(@Valid @BeanParam Deporte deporte) 
    { 
        return "Nombre: "+ deporte.getNombre()+", "+
        	   "Número de jugadores:  "+ deporte.getNumeroJugadores(); 
    }

	@POST 
	@Path("/ImportCSV") 
	public String agregarDeporteCSV(Deporte deporte) 
	{ 
	     
	    String retorno = "El deporte introducido es el "+deporte.getNombre(); 
	    retour += ", il y a "+deporte.getNumeroJugadores()+" jugadores"; 
	    return retorno; 
    } 

    
    
    



}

    
