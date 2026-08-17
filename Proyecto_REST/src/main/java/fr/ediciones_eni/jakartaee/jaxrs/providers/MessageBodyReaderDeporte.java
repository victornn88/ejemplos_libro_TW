package fr.ediciones_eni.jakartaee.jaxrs.providers;

import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.net.URLDecoder;

import fr.ediciones_eni.jakartaee.modelos.Deporte;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.MultivaluedMap;
import jakarta.ws.rs.ext.MessageBodyReader;
import jakarta.ws.rs.ext.Provider;

@Provider 
public class MessageBodyReaderDeporte implements MessageBodyReader<Deporte> { 
 
    @Override 
    public boolean isReadable(Class<?> type, Type genericType, Annotation[] annotations, MediaType mediaType) { 
         
        return type.equals(Deporte.class) && mediaType==MediaType.APPLICATION_FORM_URLENCODED_TYPE; 
    } 
 
    @Override 
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED) 
    public Deporte readFrom(Class<Deporte> type, 
    			Type genericType, 
    			Annotation[] annotations, 
    			MediaType mediaType, 
    			MultivaluedMap<String, String> httpHeaders, 
    			InputStream entityStream) throws IOException, WebApplicationException { 
        
    	int longitudContenido =Integer.parseInt(httpHeaders.get("content-length").get(0)); 
        byte[] contenidoEnByte = new byte[longitudContenido]; 
        entityStream.read(contenidoEnByte, 0, longitudContenido); 
        String contenido = new String(contenidoEnByte); 
        contenido = URLDecoder.decode(contenido,"UTF-8"); 
        contenido = contenido.replace("csv=", ""); 
        String[] datosDelDeporte = contenido.split(";"); 
         
        Deporte deporte = new Deporte(); 
        deporte.setNombre(datosDelDeporte[0]); 
        deporte.setNumeroJugadores(Integer.parseInt(datosDelDeporte[1])); 
         
        return deporte; 
    } 
}

