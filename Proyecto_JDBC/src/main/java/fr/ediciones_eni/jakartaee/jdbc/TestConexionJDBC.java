package fr.ediciones_eni.jakartaee.jdbc;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.annotation.WebServlet;

/**
 * Servlet implementation class TestConnexionJDBC
 */
@WebServlet("/TestConexionJDBC")
public class TestConexionJDBC extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public TestConexionJDBC() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter(); 
	    response.setContentType("text/plain"); 
	    String url ="jdbc:mysql://localhost/demo_jakarta"; 
	    try  
	    { 
	    	//Carga del controlador
	        //DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver()); 
	        Connection cnx = DriverManager.getConnection(url,"mysqluser", "Pa$$w0rd"); 
	        out.print("La conexión está " + (cnx.isClosed()?"cerrada":"abierta")); 
	        cnx.close(); 
	    }  
	    catch (SQLException e)  
	    { 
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
