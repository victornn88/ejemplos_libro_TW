package fr.ediciones_eni.jakartaee.jaxrs.cliente;

import java.util.List;


import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

public class TestGET_JSON {

	public static void main(String[] args) {
		Client client = ClientBuilder.newCliente(); 
        Response response =  client.target("http://localhost:8080/Proyecto_REST/REST/DeportesTest") 
							        .request() 
							        .header("Accept", MediaType.APPLICATION_JSON)
							        .get(); 
        List<Deporte> deportes = response.readEntity(new GenericType<List<Deporte>>() {});
        deportes.forEach(s->System.out.println(s));  
	}
}
