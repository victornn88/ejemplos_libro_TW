package fr.ediciones_eni.jakartaee.jaxrs.providers;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

import fr.ediciones_eni.jakartaee.modelos.Deporte;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.MultivaluedMap;
import jakarta.ws.rs.ext.MessageBodyWriter;
import jakarta.ws.rs.ext.Provider;

@Provider 
@Produces(MediaType.TEXT_PLAIN) 
public class MessageBodyWriterDeporte implements MessageBodyWriter<List<Deporte>> { 
 
    @Override 
    public boolean isWriteable(Class<?> type, Type genericType, Annotation[] annotations, MediaType mediaType) { 
        boolean isWritable=false; 
        if (List.class.isAssignableFrom(type) && genericType instanceof ParameterizedType)  
        { 
          ParameterizedType tipoConstruido = (ParameterizedType)  genericType; 
          Type[] tiposArgumentos = (tipoConstruido.getActualTypeArguments()); 
          isWritable = (tiposArgumentos.length == 1 &&  tiposArgumentos[0].equals(Deporte.class)); 
        }  
        return isWritable; 
    } 
     
    @Override 
    public long getSize(List<Deporte> t, Class<?> type, Type genericType, Annotation[] annotations, MediaType mediaType) { 
        return -1; 
    } 
 
    @Override 
    public void writeTo(List<Deporte> t, 
    						Class<?> type, 
    						Type genericType, 
    						Annotation[] annotations, 
    						MediaType mediaType, 
    						MultivaluedMap<String, Object> httpHeaders, 
    						OutputStream  entityStream) throws IOException, WebApplicationException { 
        PrintWriter pw = new PrintWriter(entityStream); 
        for(Deporte deporte :t) 
        { 
            pw.println(deporte.getNombre()+";"+deporte.getNumeroJugadores()); 
        } 
        pw.flush(); 
        pw.close(); 
    } 
}
