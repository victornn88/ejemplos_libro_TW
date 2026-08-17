package fr.ediciones_eni.jakartaee.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class CrearUnaSesion
 */
@WebServlet("/CrearUnaSesion")
public class CrearUnaSesion extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        PrintWriter pw = response.getWriter(); 
        response.setContentType("text/plain"); 
         
        //Creación u obtención de la sesión
        HttpSession session = request.getSession(); 
        pw.println("La sesión se acaba de crear:" + session.isNew()); 
        //Lectura de los atributos presentes: 
        String nombre = (String) session.getAttribute("nombre"); 
        if(nombre!=null) 
        { 
            pw.println("El atributo nombre = " + nombre); 
        } 
        else 
        { 
            pw.println("El atributo nombre no existe"); 
        } 
        String apellido = (String) session.getAttribute("apellido"); 
        if(apellido!=null) 
        { 
            pw.println("El atributo apellido = " + apellido); 
        } 
        else 
        { 
            pw.println("El atributo apellido no existe"); 
        } 
        //Escritura de atributos: 
        session.setAttribute("apellido", "RICHARD"); 
        session.setAttribute("nombre", "Thierry"); 
        //Definición de un enlace presente en la página 
        String url = request.getContextPath()+"/ruta"; 
        //Rescritura del enlace si el cliente no acepta las cookies 
        String urlEncode = response.encodeURL(url); 
        pw.println(urlEncode); 
        pw.close(); 
    } 
 
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        doGet(request, response); 
    } 
}
