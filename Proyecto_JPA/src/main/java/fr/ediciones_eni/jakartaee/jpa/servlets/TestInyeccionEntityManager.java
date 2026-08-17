package fr.ediciones_eni.jakartaee.jpa.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import fr.ediciones_eni.jakartaee.modelos.Cliente;


/**
 * Servlet implementation class TestInjectionEntityManager
 */
@WebServlet("/TestInyeccionEntityManager")
public class TestInyeccionEntityManager extends HttpServlet {
	private static final long serialVersionUID = 1L;
      
	@Inject
	EntityManager em;
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TestInyeccionEntityManager() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/plain");
		out.println(em.isOpen());
		out.close();
	}

	 
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
