package fr.ediciones_eni.jakartaee.jaxrs.interceptors;

import java.io.IOException;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.ext.Provider;
import jakarta.ws.rs.ext.ReaderInterceptor;
import jakarta.ws.rs.ext.ReaderInterceptorContext;
import jakarta.ws.rs.ext.WriterInterceptor;
import jakarta.ws.rs.ext.WriterInterceptorContext;

@Provider 
public class InterceptorDeporte implements ReaderInterceptor, WriterInterceptor { 
    @Override 
    public void aroundWriteTo(WriterInterceptorContext context) throws IOException, WebApplicationException { 
        System.out.println("Interceptor antes de la escritura"); 
        context.proceed(); 
    } 
 
    @Override 
    public Object aroundReadFrom(ReaderInterceptorContext context) throws IOException, WebApplicationException { 
        System.out.println("Interceptor antes de la lectura"); 
        return context.proceed(); 
    } 
}

