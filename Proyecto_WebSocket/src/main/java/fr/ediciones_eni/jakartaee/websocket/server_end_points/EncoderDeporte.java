package fr.ediciones_eni.jakartaee.websocket.server_end_points;

import jakarta.websocket.EncodeException;
import jakarta.websocket.Encoder;
import jakarta.websocket.EndpointConfig;

import fr.ediciones_eni.jakartaee.websocket.beans.Deporte;

public class EncoderDeporte implements Encoder.Text<Deporte> {

	@Override
	public void destroy() {
		
	}

	@Override
	public void init(EndpointConfig arg0) {
		
	}

	@Override
	public String encode(Deporte deporte) throws EncodeException {
		String representacionTextual="";
		if(deporte!=null)
		{
			representationTextual=deporte.getNombre()+";"+deporte.getNumeroJugadores();
		}
		return representacionTextual;
	}

	

}
