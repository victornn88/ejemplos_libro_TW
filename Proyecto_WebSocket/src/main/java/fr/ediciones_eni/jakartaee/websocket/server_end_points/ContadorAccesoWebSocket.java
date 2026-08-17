package fr.ediciones_eni.jakartaee.websocket.server_end_points;

import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

//import fr.editions_eni.jakartaee.websocket.beans.Deporte;
//import jakarta.websocket.EncodeException;
import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
//import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;

//@ServerEndpoint(value="/acces/{page}", encoders=EncoderDeporte.class, decoders=DecoderDeporte.class)
@ServerEndpoint(value="/acceso")
public class ContadorAccesoWebSocket {
	
	private static final Set<Session> sessionsActives = Collections.synchronizedSet(new HashSet<Session>());
	
	private void advertir()
	{
		try {
			for(Session sessionActive:sessionsActives)
			{	
				System.out.println("advertencia de una sesion");
				if(sessionActive.isOpen())
				{
					sessionActive.getBasicRemote().sendText(String.valueOf(sessionsActives.size()));
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	@OnMessage
	public void onMessage(String mensajeRecibido, Session sesion)
	{
		System.out.println("el servidor ha recibido el sigueinte mensaje: "+ mensajeRecibido);
		try {
			session.getBasicRemote().sendText(String.valueOf(sessionsActives.size()));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	//EJEMPLO ENCODER: La llamada del método sendObject con un deporte como argumento provoca el uso de la clase EncoderDeporte
	/*
	@OnMessage
	public void onMessage(String mensajeRecibido, Session sesion)
	{
		System.out.println("el servidor ha recibido el siguiente mensaje: "+ mensajeRecibido);
		try {
			Deporte deporte = new Deporte("squash", 2);
			sesion.getBasicRemote().sendObject(deporte);
		} catch (EncodeException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}*/
	//EJEMPLO DECODER: Un único método anotado con @OnMessage no es posible en una clase
	/*@OnMessage
	public void onMessage(Deporte deporte, Session sesion)
	{
		System.out.println("el servidor ha recibido el siguiente deporte: "+ deporte.getNombre());
	}*/
	
	@OnError
	public void OnError(Throwable t, Session sesion)
	{
		
	}
	@OnClose
	public void onClose(Session sesion)
	{
		sessionsActives.remove(sesion);
		System.out.println("cierre de una sesión");
		this.advertir();
	}
	@OnOpen
	public void onOpen(Session sesion)
	{
		sessionsActives.add(sesion);
		System.out.println("apertura de una sesión");
		this.advertir();
	}
}

