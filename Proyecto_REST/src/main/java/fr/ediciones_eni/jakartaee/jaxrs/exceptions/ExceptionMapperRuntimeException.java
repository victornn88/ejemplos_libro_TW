package fr.ediciones_eni.jakartaee.jaxrs.exceptions;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider  
public class ExceptionMapperRuntimeException implements ExceptionMapper<RuntimeException> { 
    @Override 
    public Response toResponse(RuntimeException exception) { 
        return Response 
            .status(Status.INTERNAL_SERVER_ERROR) 
            .entity("Error inesperado: " + exception.getMessage()) 
            .build(); 
    } 
}

