package fr.ediciones_eni.jakartaee.jpa.servlets;

import java.io.IOException;

import jakarta.persistence.EntityManager;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import fr.ediciones_eni.jakartaee.jpa.utils.JPAUtil;
import fr.ediciones_eni.jakartaee.modelos.Carnet;
import fr.ediciones_eni.jakartaee.modelos.Cliente;
import fr.ediciones_eni.jakartaee.modelos.Deporte;

/**
 * Servlet implementation class AgregarCarnet
 */
@WebServlet("/TestAgregarCarnet")
public class TestAgregarCarnet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TestAgregarCarnet() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		mettreClientEnSession(request);
		
		//Crear un nuevo contexto de persistencia
		EntityManager em = JPAUtil.getEntityManager();
		em.getTransaction().begin();
		Deporte deporte = em.find(Deporte.class, 1);
		//Uso del cliente en otro contexto que haya creado.
		Cliente clienteSeparado = (Cliente) request.getSession().getAttribute("clienteAutenticado");
		//Carnet carnet = new Carnet(deporte,clienteSeparado , 10);
		//em.persist(carnet);//provoca la PersistentObjectException: detached entity passed to persist: fr.ediciones_eni.jakartaee.modelos.Cliente
		Cliente clienteUnido = em.merge(clienteSeparado);
		Carnet carnet = new Carnet(deporte,clienteUnido , 10);
		em.persist(carnet);
		em.getTransaction().commit();
		em.close();
	}

	/**
	 * Simula una autenticación de un cliente
	 * @param request
	 */
	private void ponerClienteEnSesion(HttpServletRequest request) {
		EntityManager em = JPAUtil.getEntityManager();
		Cliente cliente = em.find(Cliente.class, 2);
		request.getSession().setAttribute("clienteAutenticado", cliente);
		em.close();//pone la entidad cliente en estado separado
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
