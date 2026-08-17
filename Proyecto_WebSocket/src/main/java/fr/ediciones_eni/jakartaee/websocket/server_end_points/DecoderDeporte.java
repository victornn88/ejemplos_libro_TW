package fr.ediciones_eni.jakartaee.websocket.server_end_points;

import jakarta.websocket.DecodeException;
import jakarta.websocket.Decoder;
import jakarta.websocket.EndpointConfig;

import fr.ediciones_eni.jakartaee.websocket.beans.Deporte;

public class DecoderDeporte implements Decoder.Text<Deporte> {

	@Override
	public void destroy() {
		
	}

	@Override
	public void init(EndpointConfig arg0) {
		
	}

	@Override
	public Deporte decode(String mensaje) throws DecodeException {
		String[] datos = mensaje.split(";");
		Deporte deporte = new Deporte();
		deporte.setNombre(datos[0]);
		deporte.setNumeroJugadores(Integer.parseInt(datos[1]));
		return deporte;
	}

	@Override
	public boolean willDecode(String mensaje) {
		return true;
	}
}
