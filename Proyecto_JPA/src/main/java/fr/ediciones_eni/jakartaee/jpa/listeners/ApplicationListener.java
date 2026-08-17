package fr.ediciones_eni.jakartaee.jpa.listeners;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class ApplicationListener implements ServletContextListener {
	private static EntityManagerFactory emf; 
    
	 
    public static EntityManagerFactory getEmf() { 
        return emf; 
    } 
 
    public static void setEmf(EntityManagerFactory emf) { 
        ApplicationListener.emf = emf; 
    } 
     
    public void contextDestroyed(ServletContextEvent arg0)  {  
        if(this.emf!=null && this.emf.isOpen()) 
        { 
            this.emf.close(); 
        } 
    } 
 
    public void contextInitialized(ServletContextEvent arg0)  {  
         this.emf = Persistence.createEntityManagerFactory("PU_JPA"); 
    }

}
