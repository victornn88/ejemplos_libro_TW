package fr.ediciones_eni.jakartaee.servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import fr.ediciones_eni.jakartaee.modelos.Deporte;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ListarDeportesDisponibles
 */
@WebServlet("/ListarDeportesDisponibles")
public class ListarDeportesDisponibles extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public ListarDeportesDisponibles() {
        // TODO Auto-generated constructor stub
    }

    protected void doGet(HttpServletRequest   request, HttpServletResponse response) throws ServletException, IOException { 
        //Constitución de la lista de deporte 
        //Normalmente, este código está en la capa de acceso a los datos 
        List<Deporte> deportes = new ArrayList<>(); 
        deportes.add(new Deporte("Badminton", 2)); 
        deportes.add(new Deporte("Padel", 2)); 
        deportes.add(new Deporte("squash", 2)); 
        deportes.add(new Deporte("Tenis", 2)); 
        //Establecimiento de esta lista como atributos de consulta
        request.setAttribute("listaDeportes", deportes); 
        //Delegación de la visualización a la JSP llamada MostrarDeporte 
        RequestDispatcher rd = this.getServletContext().getNamedDispatcher("MostrarDeporte"); 
        rd.forward(request, response); 
    } 
    		 
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
        doGet(request, response); 
    } 


}
