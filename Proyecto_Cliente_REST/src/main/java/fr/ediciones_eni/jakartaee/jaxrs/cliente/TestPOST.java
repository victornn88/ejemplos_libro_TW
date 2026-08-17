package fr.ediciones_eni.jakartaee.jaxrs.cliente;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.Form;
import jakarta.ws.rs.core.Response;

public class TestPOST {

	public static void main(String[] args) {
		Deporte deporte = new Deporte(); 
        deporte.setNombre("squash"); 
        deporte.setNumeroJugadores(2); 
        Entity<Form> entityDeporte =Entity.form(new Form() 
							            .param("nombre", deporte.getNombre()) 
							            .param("numeroJugadores",  
							            		String.valueOf(deporte.getNumeroJugadores()))); 
        Client client = ClientBuilder.newClient(); 
        Response reponse = client.target("http://localhost:8080/Proyecto_REST/REST/DeportesTest") 
        						 .request()
        						 .post(entityDeporte);
        
        System.out.println(reponse.readEntity(String.class)); 
        
        client.target("http://localhost:8080/Proyecto_REST/REST/DeportesTest").request().put(Entity.json(deporte));
	}

}
