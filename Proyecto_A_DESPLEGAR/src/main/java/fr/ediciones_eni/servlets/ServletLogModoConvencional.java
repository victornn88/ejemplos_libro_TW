package fr.ediciones_eni.servlets;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.juli.logging.Log;
import org.apache.juli.logging.LogFactory;

/**
 * Servlet implementation class ServletLogModoConvencional
 */
@WebServlet("/ServletLogModoConvencional")
public class ServletLogModoConvencional extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	//Envío de los logs de errores e información
    	Log logger = LogFactory.getLog(ServletLogModoConvencional.class);
    	logger.error("Mensaje de error debido a un problema bloqueante");
    	logger.info("Mensaje de información que indica que se pasa por aquí");
    	
    	//Se tranfiere la consuta a la página de inicio
    	RequestDispatcher rd = request.getRequestDispatcher("/index.html");
    	rd.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
