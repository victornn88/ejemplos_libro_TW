package fr.ediciones_eni.jakartaee.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.annotation.WebServlet;

/**
 * Servlet implementation class CrearUnaCookie
 */
@WebServlet("/CrearUnaCookie")
public class CrearUnaCookie extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public CrearUnaCookie() {
        // TODO Auto-generated constructor stub
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        Cookie cookie = new Cookie("clave", "valor"); 
        cookie.setVersion(1); 
        cookie.setComment("hola"); 
        //cookie.setDomain(".ejemplo.com"); 
        //cookie.setPath(request.getContextPath()); 
        cookie.setMaxAge(1000); 
        //cookie.setSecure(true); 
        cookie.setHttpOnly(true); 
        response.addCookie(cookie); 
    } 
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        doGet(request, response); 
    } 

}
