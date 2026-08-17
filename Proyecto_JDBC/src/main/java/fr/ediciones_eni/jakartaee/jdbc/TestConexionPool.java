package fr.ediciones_eni.jakartaee.jdbc;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.annotation.WebServlet;

/**
 * Servlet implementation class TestConnexionJDBC
 */
@WebServlet("/TestStatementExecute")
public class TestConexionPool extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public TestConnexionPool() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter(); 
	    try { 
	        Context context = new InitialContext(); 
	        DataSource dataSource = (DataSource) context.lookup("java:comp/env/jdbc/pool_bdd_jdbc"); 
	        out.println(dataSource.getClass().getName()); 
	        
	        Connection cnx = dataSource.getConnection(); 
	        out.print("La conexión está " + (cnx.isClosed()?"cerrada":"abierta")); 
	        cnx.close();//La conexión no está físicamente cerrada, se sustituye por el pool de conexión
	    } catch (NamingException | SQLException e) { 
	        out.println("Se ha producido un error durante la conexión:"); 
	        out.println(e.getMessage()); 
	        e.printStackTrace(); 
	    } 
	    out.close(); 
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
