package fr.ediciones_eni.jakartaee.websocket.client_end_points;

import jakarta.websocket.ClientEndpoint;
import jakarta.websocket.OnClose;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;

@ClientEndpoint 
public class NumeroAccesosSimultaneosClientEndPoint  
{ 
 
    @OnMessage 
    public void onMessage(String mensaje, Session sesion) 
    { 
        System.out.println("el cliente ha recibido el sigueinte mensaje:"  +mensaje); 
    } 
    @OnClose 
    public void onClose(Session sesion) 
    { 
        System.out.println("Comunicación terminada"); 
    } 
    @OnOpen 
    public void onOpen(Session sesion) 
    { 
        System.out.println("Comunicación establecida"); 
    } 
}
