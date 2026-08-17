package fr.ediciones_eni.servlets;

import java.io.IOException;
import java.util.logging.Logger;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ServletLogModeTomcat
 */
@WebServlet("/ServletLogModeTomcat")
public class ServletLogModeTomcat extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//Envío de los logs de errores e información
		Exception origenProblema = new Exception("Excepción en el origen del problema");
    	this.log("Mensaje de error debido a un problema bloqueante",origenProblema);
    	this.log("Mensaje de información que indica que se pasa por aquí");
    	
    	//Se tranfiere la consuta a la página de inicio
    	RequestDispatcher rd = request.getRequestDispatcher("/index.html");
    	rd.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
