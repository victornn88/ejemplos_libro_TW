package fr.ediciones_eni.jakartaee.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import fr.ediciones_eni.jakartaee.modelos.Terreno;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ConfirmacionAgregarTerreno
 */
@WebServlet( 
        name="ConfirmacionAgregarTerreno", 
        value="/ResumenNuevoTerreno") 
public class ConfirmacionAgregarTerreno extends HttpServlet  
{ 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        //Lectura de los atributos de la consulta
        Terreno terrenoAgregado = (Terreno)request.getAttribute("terrenoAgregado"); 
        //Escritura de la respuesta
        //Los encabezados
        response.setStatus(HttpServletResponse.SC_OK); 
        response.setContentType("text/html"); 
        response.setCharacterEncoding("UTF-8"); 
        //El cuerpo 
        PrintWriter pw = response.getWriter(); 
        pw.println("<!DOCTYPE html>"); 
        pw.println("<html>"); 
        pw.println("<head>"); 
        pw.println("<meta charset=\"UTF-8\">"); 
        pw.println("<title>Confirmación de la adición de un terreno de juego</title>"); 
        pw.println("</head>"); 
        pw.println("<body>"); 
        pw.println("Visualización después de la delegación<br/>"); 
        pw.println("Confirmación de la adición del terreno de juego " + terrenoAgregado.getCodigo()); 
        
        //Inclusión del pie de página 
        RequestDispatcher rd = request.getRequestDispatcher("/pieDePagina.html"); 
        rd.include(request, response); 
        
        pw.println("</body>"); 
        pw.flush(); 
        pw.close(); 
    } 
 
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        doGet(request, response); 
    } 
}

