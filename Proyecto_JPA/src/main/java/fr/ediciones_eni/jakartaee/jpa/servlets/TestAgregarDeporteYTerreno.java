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
import fr.ediciones_eni.jakartaee.modelos.Deporte;
import fr.ediciones_eni.jakartaee.modelos.Superficie;
import fr.ediciones_eni.jakartaee.modelos.Terreno;

/**
 * Servlet implementation class TestAgregarDeporteYTerreno
 */
@WebServlet("/TestAgregarDeporteYTerreno")
public class TestAgregarDeporteYTerreno extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TestAgregarDeporteYTerreno() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/plain");
		//Deporte deporte = new Deporte("Badminton", 2);
		//deporte.getTerrenosCompatibles().add(new Terreno("T1",Superficie.HORMIGON));
		Terreno terreno = new Terreno("T4",Superficie.PARQUET);
		terreno.getDeportesPermitidos().add(new Deporte("Squash",2));
		EntityManager em = JPAUtil.getEntityManager();
		em.getTransaction().begin();
		try
		{
			//em.persist(deporte);
			em.persist(terreno);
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
