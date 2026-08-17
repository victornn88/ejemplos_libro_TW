package fr.ediciones_eni.jakartaee.jaxrs.cliente;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.Response;

public class TestPOST_JSON {

	public static void main(String[] args) {
		Deporte deporte = new Deporte(); 
        deporte.setNombre("squash"); 
        deporte.setNumeroJugadores(2); 
        
        Client client = ClientBuilder.newClient(); 
        Response reponse = client.target("http://localhost:8080/Proyecto_REST/REST/DeportesTest")
        						 .request()
        						 .post(Entity.json(deporte));
        
        System.out.println(reponse.readEntity(String.class));      
	}

}
