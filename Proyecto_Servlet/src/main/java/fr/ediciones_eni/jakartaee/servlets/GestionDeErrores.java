package fr.ediciones_eni.jakartaee.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class GestionDeErrores
 */
@WebServlet("/GestionDeErrores")
public class GestionDeErrores extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public GestionDeErrores() {
        // TODO Auto-generated constructor stub
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        //response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); 
        response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,"Error grave"); 
    } 
    		 
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        doGet(request, response); 
    } 


}
