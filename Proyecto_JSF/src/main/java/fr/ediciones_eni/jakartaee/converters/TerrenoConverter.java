package fr.ediciones_eni.jakartaee.converters;

import fr.ediciones_eni.jakartaee.modelos.Superficie;
import fr.ediciones_eni.jakartaee.modelos.Terreno;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

@FacesConverter(value="TerrenoConverter") 
public class TerrenoConverter implements Converter<Terreno>  
{ 
	@Override
	public Terreno getAsObject(FacesContext context, UIComponent component, String value) {
		return new Terreno(value, Superficie.HORMIGON);
	}
	
	@Override
	public String getAsString(FacesContext context, UIComponent component, Terreno value) {
		return value!=null?value.getCodigo():"";
	}
}

