package fr.ediciones_eni.jakartaee.jpa.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import fr.ediciones_eni.jakartaee.modelos.Cliente;

/**
 * Servlet implementation class TestInyeccionBasica
 */
@WebServlet("/TestInyeccionBasica")
public class TestInyeccionBasica extends HttpServlet {
	private static final long serialVersionUID = 1L;
    @Inject
    private Cliente cliente;
    
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TestInyeccionBasica() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response. getWriter();
		response.setContentType("text/plain");
		if(cliente!=null)
		{
			out.println("La inyección a fonccionado");
		}
		else
		{
			out.println("La inyección no ha funcionado");
		}
		out.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
