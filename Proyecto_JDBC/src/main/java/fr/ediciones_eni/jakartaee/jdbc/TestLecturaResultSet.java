package fr.ediciones_eni.jakartaee.jdbc;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import fr.ediciones_eni.jakartaee.modelos.Cliente;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.annotation.WebServlet;

/**
 * Servlet implementation class TestConnexionJDBC
 */
@WebServlet("/TestLecturaResultSet")
public class TestLecturaResultSet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public TestLecturaResultSet() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    PrintWriter out = response.getWriter(); 
	    //Creación de una lista de clientes 
	    List<Cliente> listaClientes = new ArrayList<Cliente>(); 
	    try  
	    { 
	        Context context = new InitialContext(); 
	        DataSource dataSource = (DataSource) context.lookup("java:comp/env/jdbc/pool_bdd_jdbc"); 
	        try(Connection cnx = dataSource.getConnection()) 
	        { 
	            String sql = "select identificador, nombre, apellido from clientes"; 
	            Statement stmt = cnx.createStatement(); 
	            ResultSet rs = stmt.executeQuery(sql); 
	            while(rs.next()) 
	            { 
	                Cliente c = new Cliente(); 
	                //2 soluciones de lectura: 
	                //c.setIdentificador(rs.getInt("identificador")); 
	                c.setIdentificador(rs.getInt(1)); 
	                c.setNombre(rs.getString(2)); 
	                //El apellido puede ser nulo: 
	                String apellido = rs.getString(3); 
	                if(rs.wasNull()) 
	                { 
	                    apellido="Sin  apellido"; 
	                } 
	                c.setApellido(apellido); 
	                //Adición del cliente a la lista 
	                listaClientes.add(c); 
	            } 
	            stmt.close();//cierre implícito del último ResultSet abierto
	            //Utilización de la lista listaClientes 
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
