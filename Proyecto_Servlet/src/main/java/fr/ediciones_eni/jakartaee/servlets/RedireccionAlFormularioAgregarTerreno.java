package fr.ediciones_eni.jakartaee.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class RedireccionAlFormularioAgregarTerreno
 */
@WebServlet("/Redirection") 
public class RedireccionAlFormularioAgregarTerreno extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        //response.setStatus(HttpServletResponse.SC_MOVED_TEMPORARILY); 
        //response.setHeader("Location", request.getContextPath()+"/formularioAgregarTerreno.html"); 
        //ou
        response.sendRedirect(request.getContextPath()+"/formularioAgregarTerreno.html");

    } 
			 
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        doGet(request, response); 
    } 


}
