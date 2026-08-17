package fr.ediciones_eni.jakartaee.jpa.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import fr.ediciones_eni.jakartaee.jpa.utils.JPAUtil;
import fr.ediciones_eni.jakartaee.modelos.Cliente;
import fr.ediciones_eni.jakartaee.modelos.ClienteLigero;
import fr.ediciones_eni.jakartaee.modelos.Mensaje;

/**
 * Servlet implementation class SeleccionarCliente
 */
@WebServlet("/TestJPQL")
public class TestJPQL extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TestJPQL() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/plain");
		
		EntityManager em = JPAUtil.getEntityManager();


		Query query = em.createQuery("SELECT new fr.ediciones_eni.jakartaee.modelos.ClienteLigero(c.nombre, c.apellido) FROM Cliente c");
		List<ClienteLigero> clientesLigeros = query.getResultList();
		for(ClienteLigero clienteLigero : clientesLigeros)
		{
			out.println(clienteLigero.getNombre()+" "+clienteLigero.getApellido());
		}
		
		//EJEMPLO CRITERIO
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<Cliente> consultaClientes = cb.createQuery(Cliente.class);
		//Definición de la fuente de información
		Root<Cliente> sourceClientes=consultaClientes.from(Cliente.class);
		//Selección de todos los clientse:
		CriteriaQuery<Cliente> cqTodosLosClientes = consultaClientes.select(fuenteClientes);
		TypedQuery<Cliente> queryCriteria = em.createQuery(cqTodosLosClientes);
		List<Cliente> clientes = queryCriteria.getResultList();
		out.println("Número total cliente: " + clientes.size());
		//Selección de los clientes de apellido RICHARD
		CriteriaQuery<Cliente> cqClientesRICHARD = consultaClientes.select(fuenteClientes).where(cb.equal(fuenteClientes.get("apellido"), "RICHARD"));
		TypedQuery<Cliente> queryCriteriaRICHARD = em.createQuery(cqClientesRICHARD);
		List<Cliente> clientesRICHARD = queryCriteriaRICHARD.getResultList();
		out.print("Número de clientes RICHARD: " + clientesRICHARD.size());		
		
		em.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
