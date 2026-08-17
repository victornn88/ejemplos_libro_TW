package fr.ediciones_eni.jakartaee.jpa.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import fr.ediciones_eni.jakartaee.jpa.utils.JPAUtil;
import fr.ediciones_eni.jakartaee.modelos.Cliente;
import fr.ediciones_eni.jakartaee.modelos.Mensaje;

/**
 * Servlet implementation class TestSeleccionarClienteYMensajes
 */
@WebServlet("/TestSeleccionarClienteYMensajes")
public class TestSeleccionarClienteYMensajes extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TestSeleccionarClienteYMensajes() {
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
			//consulta sql selección cliente
			Cliente cliente = em.find(Cliente.class, 2);
			if(cliente!=null)
			{
				out.println("Cliente encontrado");
				//consulta sql selección mensajes
				List<Mensaje> mensajes = cliente.getMensajes();
				out.println("Número de mensajes: " + mensajes.size());
			}
			else
			{
				out.println("Cliente inexistente");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
			out.println("Se ha producido un error durante de la búsqueda del cliente:");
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
