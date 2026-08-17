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

import fr.ediciones_eni.jakartaee.jpa.dal.DAO;
import fr.ediciones_eni.jakartaee.jpa.utils.Transactional;
import fr.ediciones_eni.jakartaee.modelos.Direccion;
import fr.ediciones_eni.jakartaee.modelos.Cliente;

/**
 * Servlet implementation class TestInyeccionTransaccion
 */
@WebServlet("/TestInyeccionTransaccion")
public class TestInyeccionTransaccion extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	@Inject
	private DAO dao;
	 /**
     * @see HttpServlet#HttpServlet()
     */
    public TestInyeccionTransaccion() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		dao.guardar(new Cliente("Injection","Dependances", new Direccion("CDI", 35000, "Jakarta EE"),"cdi@jakartaee.com","secret"));
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
