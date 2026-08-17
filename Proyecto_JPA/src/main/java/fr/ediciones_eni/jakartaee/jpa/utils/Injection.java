package fr.ediciones_eni.jakartaee.jpa.utils;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Injection  
{ 
 
    @Inject 
    private EntityManagerFactory emf; 
     
    @Produces @ApplicationScoped 
    public EntityManagerFactory getEntityManagerFactory() 
    { 
        System.out.println("creation EntityManagerFactory"); 
        return Persistence.createEntityManagerFactory("PU_JPA"); 
    } 
     
    @Produces @RequestScoped 
    public EntityManager getEntityManager() 
    { 
        System.out.println("creation EntityManager"); 
        return emf.createEntityManager(); 
    }     
}
