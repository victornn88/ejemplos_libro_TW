package fr.ediciones_eni.jakartaee.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import fr.ediciones_eni.jakartaee.modelos.Deporte;
import fr.ediciones_eni.jakartaee.modelos.Superficie;
import fr.ediciones_eni.jakartaee.modelos.Terreno;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class AgregarTerreno
 */
@WebServlet("/AgregarTerreno") 
public class AgregarTerreno extends HttpServlet  
{ 
    private static final long serialVersionUID = 1L; 
        
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
    	//Lectura de la información de la consulta
        String codigoTerreno = request.getParameter("codigoTerreno"); 
        String[] deportesPermitidos = request.getParameterValues("deportesPermitidos"); 
         
        //Realización del tratamiento de negocio (Normalmente en las clases del proyecto) 
        Terreno terrenoAgregado = new Terreno(codigoTerreno, Superficie.HORMIGON); 
        //System.out.println("Código del terreno:" + codigoTerreno); 
        for(String codigoDeporte:deportesPermitidos) 
        { 
            //System.out.println("Codigo deporte permitido:" + codigoDeporte); 
            Deporte deporte = new Deporte(); 
            deporte.setIdentificador(Integer.parseInt(codigoDeporte)); 
            terrenoAgregado.getDeportesPermitidos().add(deporte); 
            //... 
        } 
        
        /*
        //Escritura de la respuesta
        //Las cabeceras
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
        pw.println("Confirmación de la adición del terreno de juego" + terrenoAgregado.getCodigo()); 
        pw.println("</body>"); 
        pw.flush(); 
        pw.close(); 
		*/
        
        //!!!!!!
        //Sustituido por el siguiente código para delegar la visualización a otro servlet:
        //Adición de información adicional para el recurso que se encarga de la visualización
        request.setAttribute("terrenoAgregado", terrenoAgregado); 
                 
        RequestDispatcher rd = this.getServletContext().getNamedDispatcher("ConfirmacionAgregarTerreno"); 
        rd.forward(request, response); 

    } 
}

