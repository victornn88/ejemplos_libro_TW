package fr.ediciones_eni.jakartaee.servlets;

import java.io.IOException;

import fr.ediciones_eni.jakartaee.modelos.Direccion;
import fr.ediciones_eni.jakartaee.modelos.Cliente;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class PonerUnClienteEnSesion
 */
@WebServlet("/PonerUnClienteEnSesion")
public class PonerUnClienteEnSesion extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public PonerUnClienteEnSesion() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
    	//Este ejemplo tiene el objetivo de resaltar el interés de EL comparado con java en una JSP 
    		         
    	//Crear un cliente 
    	Cliente cliente = new Cliente("RICHARD", "Thierry", new Direccion("calle de la República, 7", 35000, "RENNES"), null); 
    	//Cliente cliente = new Cliente("RICHARD", "Thierry", null, "suemail@sudominio.es"); 
   
    	//Ubicación del cliente en sesión 
    	request.getSession().setAttribute("unCliente", cliente); 
    		         
    	//Delegación de la visualización a una JSP 
    	RequestDispatcher rd = request.getRequestDispatcher("/JavaVersusEL.jsp"); 
    	rd.forward(request, response); 
    }


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
