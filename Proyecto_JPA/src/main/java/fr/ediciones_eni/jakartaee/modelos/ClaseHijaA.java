package fr.ediciones_eni.jakartaee.modelos;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity 
@DiscriminatorValue("ClaseHijaA") 
public class ClaseHijaA extends ClaseRaiz {
	private String variableMiembroClaseHijaA;

	public String getVariableMiembroClaseHijaA() {
		return variableMiembroClaseHijaA;
	}

	public void setVariableMiembroClaseHijaA(String variableMiembroClaseHijaA) {
		this.variableMiembroClaseHijaA = variableMiembroClaseHijaA;
	}
}

