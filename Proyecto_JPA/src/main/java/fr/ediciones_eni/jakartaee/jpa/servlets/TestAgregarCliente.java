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
import fr.ediciones_eni.jakartaee.modelos.Direccion;
import fr.ediciones_eni.jakartaee.modelos.Cliente;

/**
 * Servlet implementation class AgregarCliente
 */
@WebServlet("/TestAgregarCliente")
public class TestAgregarCliente extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TestAgregarCliente() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/plain");
		Cliente cliente = new Cliente("Thierry", "RICHARD", new Direccion("calle de la república, 7",35000,"RENNES"), "mimail@midominio.com","mdp");
		cliente.setIdioma("es"); 
		EntityManager em = JPAUtil.getEntityManager();
		//Las 2 líneas sigueintes provocan una TransactionRequiredException. Es necesario hacer las operaciones SQL en una transacción
		//em.persist(cliente);
		//em.flush();
		em.getTransaction().begin();
		try
		{
			em.persist(cliente);
			em.flush();
			em.getTransaction().commit();
			out.println("Adición realizado con éxito");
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
