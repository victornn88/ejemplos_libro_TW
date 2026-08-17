package fr.ediciones_eni.jakartaee.jaxrs.filters;

import java.io.IOException;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.ext.Provider;

@Provider 
@TraceExport 
public class ContainerFilterExport implements ContainerRequestFilter  
{ 
    @Override 
    public void filter(ContainerRequestContext requestContext) throws IOException { 
        System.out.println("Exportación en curso "+ requestContext.getUriInfo().getPath()); 
    } 
}

