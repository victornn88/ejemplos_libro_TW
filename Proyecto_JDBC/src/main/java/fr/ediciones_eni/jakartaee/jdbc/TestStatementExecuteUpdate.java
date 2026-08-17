package fr.ediciones_eni.jakartaee.jdbc;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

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
@WebServlet("/TestStatementExecuteUpdate")
public class TestStatementExecuteUpdate extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public TestStatementExecuteUpdate() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    PrintWriter out = response.getWriter(); 
	    try  
	    { 
	        Context context = new InitialContext(); 
	        DataSource dataSource = (DataSource) context.lookup("java:comp/env/jdbc/pool_bdd_jdbc"); 
	        try(Connection cnx = dataSource.getConnection()) 
	        { 
	        	String sql = "update clientes set nombre=UPPER(nombre) where identificador=1;"; 
	        	Statement stmt = cnx.createStatement(); 
	        	int numeroLineasAfectadas = stmt.executeUpdate(sql); 
	        	if(numeroLineasAfectadas==0) 
	        	{ 
	        		//error 
	        	} 	
	        	else  
	        	{ 
	        		//éxito (1 línea afectada por la restricción de la clave primaria) 
	        	} 
	        	stmt.close();//cierre implícito del último ResultSet abierto 
	        } 
	    }  
	    catch (NamingException|SQLException e)  
	    { 
	        //... 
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
