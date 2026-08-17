package fr.ediciones_eni.jakartaee.modelos;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity 
@DiscriminatorValue("ClaseHijaB") 
public class ClaseHijaB extends ClaseRaiz {
	private String variableMiembroClaseHijaB;

	public String getVariableMiembroClaseHijaB() {
		return variableMiembroClaseHijaB;
	}

	public void setVariableMiembroClaseHijaB(String variableMiembroClaseHijaB) {
		this.variableMiembroClaseHijaB = variableMiembroClaseHijaB;
	}
}
