package fr.ediciones_eni.jakartaee.jpa.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.persistence.EntityManager;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import fr.ediciones_eni.jakartaee.jpa.utils.JPAUtil;
import fr.ediciones_eni.jakartaee.modelos.Cliente;

/**
 * Servlet implementation class TestModificarCliente
 */
@WebServlet("/TestModificarCliente")
public class TestModificarCliente extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TestModificarCliente() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/plain");
		EntityManager em = JPAUtil.getEntityManager();
		try
		{
			Cliente cliente = em.find(Cliente.class, 1);
			if(cliente!=null)
			{
				out.println("Cliente encontrado");
				em.getTransaction().begin();
				cliente.setTema("NEUTRE");
				em.getTransaction().commit();
				out.println("Cliente modificado");
			}
			else
			{
				out.println("Cliente inexistente");
			}
		}
		catch(Exception e)
		{
			if(em.getTransaction().isActive())
			{
				em.getTransaction().rollback();
			}
			e.printStackTrace();
			out.println("Se ha producido un error:");
			out.println(e.getMessage());
		}
		em.close();
		out.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
