package fr.ediciones_eni.jakartaee.jpa.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import fr.ediciones_eni.jakartaee.jpa.listeners.ApplicationListener;
import fr.ediciones_eni.jakartaee.jpa.utils.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/TestConnexion")
public class TestConnexion extends HttpServlet{

	protected void doGet(HttpServletRequest request, HttpServletResponse  response) throws ServletException, IOException  
	{ 
	    PrintWriter out = response.getWriter(); 
	    response.setContentType("text/plain"); 
	     
	    if(ApplicationListener.getEmf().isOpen()) 
	    { 
	        //EntityManager em = ApplicationListener.getEmf().createEntityManager();
	    	EntityManager em = JPAUtil.getEntityManager();
	        if(em.isOpen()) 
	        { 
	            out.print("Conexión JPA con éxito"); 
	            em.close(); 
	        } 
	    } 
	     
	    out.close(); 
	}

}
