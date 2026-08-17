package fr.ediciones_eni.jakartaee.validators;

import jakarta.faces.application.FacesMensaje;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;

@FacesValidator(value="ObligatorioValidator") 
public class ObligatorioValidator implements Validator<Object> { 
 
    @Override 
    public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException 
    { 
        if(value==null || value.toString().trim().isEmpty()) 
        { 
            throw new ValidatorException( 
                        new FacesMensaje(FacesMensaje.SEVERITY_ERROR, 
                        				context.getApplication() 
                        						.getResourceBundle(context, "msgs") 
                        						.getString("zone.error.obligatorio"), 
                                        "detalle")); 
        } 
    }

}

