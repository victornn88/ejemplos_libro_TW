package fr.ediciones_eni.jakartaee.jaxrs.cliente;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.Response;

public class TestGETConId  
{ 
    public static void main(String[] args)  
    { 
        Client client = ClientBuilder.newClient(); 
        int idDeporte=10; 
        Response response = client.target("http://localhost:8080/Proyecto_REST/REST/DeportesTest") 
        .path(String.valueOf(idDeporte)) 
        .request() 
        .get(); 
        System.out.println(response.readEntity(String.class)); 
    } 
}

