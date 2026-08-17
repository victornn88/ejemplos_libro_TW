package fr.ediciones_eni.jakartaee.websocket;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

import fr.ediciones_eni.jakartaee.websocket.client_end_points.NumeroAccesosSimultaneosClientEndPoint;
import jakarta.websocket.ContainerProvider;
import jakarta.websocket.DeploymentException;
import jakarta.websocket.Session;
import jakarta.websocket.WebSocketContainer;

public class TestClientWebSocket {

	public static void main(String[] args) {

		
		try {
			WebSocketContainer contenedor = ContainerProvider.getWebSocketContainer();

			Session sesion = contenedor.connectToServer(NumeroAccesosSimultaneosClientEndPoint.class,     
														new URI("ws://localhost:8080/Proyecto_WebSocket/acceso"));
			
			sesion.getBasicRemote().sendText("Hola del cliente");
			
			//sesion.close();
		} catch (DeploymentException | IOException | URISyntaxException e) {
			
			e.printStackTrace();
		}

	}

}
