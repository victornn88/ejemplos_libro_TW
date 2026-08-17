package fr.ediciones_eni.jakartaee.jaxrs.cliente;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.Response;

public class TestGET {

	public static void main(String[] args) {
		Client client = ClientBuilder.newClient(); 
        Response response =  cliente.target("http://localhost:8080/Proyecto_REST/REST/DeportesTest") 
							        .request() 
							        .get(); 
        System.out.println(response.readEntity(String.class)); 

	}

}
