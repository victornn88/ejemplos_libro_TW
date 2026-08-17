package fr.ediciones_eni.jakartaee.jpa.utils;

import fr.ediciones_eni.jakartaee.jpa.listeners.ApplicationListener;
import jakarta.persistence.EntityManager;

public class JPAUtil {
	
	public static EntityManager getEntityManager() 
    { 
        return ApplicationListener.getEmf().createEntityManager(); 
    } 
}
