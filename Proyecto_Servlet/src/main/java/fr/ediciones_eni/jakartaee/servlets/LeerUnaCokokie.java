package fr.ediciones_eni.jakartaee.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class LeerUnaCookie
 */
@WebServlet("/LeerUnaCookie")
public class LeerUnaCookie extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        //Recuperación de las cookies presentes 
        Cookie[] cookies = request.getCookies(); 
        //Si hay cookies, es posible leerlas
        if(cookies != null) 
        { 
            for(Cookie cookie : cookies) 
            { 
                //Mostrar el nombre y el valor de la cookie 
                System.out.println("Cookie " + cookie.getName()); 
                System.out.println("=>Valor: " + cookie.getValue()); 
            } 
        } 
    } 
 
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        doGet(request, response); 
    } 


}
