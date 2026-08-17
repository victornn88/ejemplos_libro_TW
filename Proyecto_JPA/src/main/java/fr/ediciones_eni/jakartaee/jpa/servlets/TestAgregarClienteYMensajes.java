package fr.ediciones_eni.jakartaee.jpa.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import jakarta.persistence.EntityManager;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import fr.ediciones_eni.jakartaee.jpa.utils.JPAUtil;
import fr.ediciones_eni.jakartaee.modelos.Direccion;
import fr.ediciones_eni.jakartaee.modelos.Cliente;
import fr.ediciones_eni.jakartaee.modelos.Mensaje;

/**
 * Servlet implementation class TestAgregarClienteYMensajes
 */
@WebServlet("/TestAgregarClienteYMensajes")
public class TestAgregarClienteYMensajes extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TestAgregarClienteYMensajes() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/plain");
		Cliente cliente = new Cliente("Thierry", "RICHARD", new Direccion("Calle de la república, 7",35000,"RENNES"), "miemail@midominio.com","mdp");
		cliente.setIdioma("es"); 
		EntityManager em = JPAUtil.getEntityManager();
		em.getTransaction().begin();
		try
		{
			cliente.getMensajes().add(new Mensaje("primer mensaje", new Date()));
			cliente.getMensajes().add(new Mensaje("segundo mensaje", new Date()));
			em.persist(cliente);
			em.getTransaction().commit();
			out.println("Adición realizada con éxito");
		}
		catch(Exception e)
		{
			em.getTransaction().rollback();
			e.printStackTrace();
			out.println("Se ha producido un error durante la adición:");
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
