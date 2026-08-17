package fr.ediciones_eni.jakartaee.jaxrs.cliente;

import java.io.IOException;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.ClientRequestContext;
import jakarta.ws.rs.client.ClientRequestFilter;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;

@Provider 
public class RequestCliente implements ClientRequestFilter  
{ 
    @Override 
    public void filter(ClientRequestContext requestContext) throws IOException  
    { 
        System.out.println("Se ha enviado una consulta"); 
    } 
    
    public static void main(String[] args)  
    { 
        Client client = ClientBuilder.newClient(); 
        Response reponse = client.target("http://localhost:8080/Proyecto_REST/REST/DeportesTest") 
						            .register(RequestCliente.class) 
						            .request() 
						            .get(); 
        System.out.println(reponse.readEntity(String.class)); 
    }

}

