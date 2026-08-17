package fr.ediciones_eni.jakartaee.jaxrs.filters;

import java.io.IOException;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;

@Provider 
public class ContainerFilterComplejoDeportivo implements ContainerRequestFilter, ContainerResponseFilter  
{ 
    @Override 
    public void filter(ContainerRequestContext requestContext) throws IOException { 
        System.out.println("Filtro antes de la ejecución del método de recurso"); 
    } 
     
    @Override 
    public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext) throws IOException { 
        System.out.println("Filtro después de la ejecución del método de recurso"); 
    } 
}

