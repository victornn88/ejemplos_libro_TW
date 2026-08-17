package fr.ediciones_eni.jakartaee.jaxrs;


import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

@ApplicationPath("/REST")
public class ConfigurationApplicationREST extends Application {

	/*@Override
	public Set<Class<?>> getClases() {
		HashSet<Class<?>> clasesAUtilizar = new HashSet<Class<?>>();
		clasesAUtilizar.add(ContainerFilterComplejoDeportivo.class);
		clasesAUtilizar.add(ContainerFilterExport.class);
		clasesAUtilizar.add(MessageBodyReaderDeporte.class);
		clasesAUtilizar.add(MessageBodyWriterDeporte.class);
		return clasesAUtilizar;
	}
	
	@Override
	public Set<Object> getSingletons() {
		HashSet<Object> objetsAUtiliser = new HashSet<Object>();
		objetsAUtiliser.add(new InterceptorDeporte());
		return super.getSingletons();
	}*/
}
