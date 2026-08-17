package fr.ediciones_eni.jakartaee.jdbc;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import fr.ediciones_eni.jakartaee.modelos.Direccion;
import fr.ediciones_eni.jakartaee.modelos.Cliente;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.annotation.WebServlet;

/**
 * Servlet implementation class TestConnexionJDBC
 */
@WebServlet("/TestPreparedStatementExecuteUpdate")
public class TestPreparedStatementExecuteUpdate extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public TestPreparedStatementExecuteUpdate() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    PrintWriter out = response.getWriter(); 
	    try  
	    { 
	        Cliente nuevoCliente = new Cliente("RICHARD",  
	        									"Thierry",  
	        									new Direccion("calle de la República", 35000, "RENNES"),  
	        									"miemail@midominio.es"); 
	        Context context = new InitialContext(); 
	        DataSource dataSource = (DataSource) context.lookup("java:comp/env/jdbc/pool_bdd_jdbc"); 
	        try(Connection cnx = dataSource.getConnection()) 
	        { 
	            String sql = "insert into clients(nombre, apellido, email, calle, codigo_postal, ciudad) values (?,?,?,?,?,?)"; 
	            //Creación del objeto PreparedStatement como respuesta a que la clave primaria se devuelva
	            PreparedStatement pstmt = cnx.prepareStatement(sql,	Statement.RETURN_GENERATED_KEYS); 
	            //Asignación de los valores
	            pstmt.setString(1, nuevoCliente.getNombre()); 
	            pstmt.setString(2, nuevoCliente.getApellido()); 
	            pstmt.setString(3, nuevoCliente.getEmail()); 
	            pstmt.setString(4, nuevoCliente.getDireccion().getCalle()); 
	            pstmt.setInt(5, nuevoCliente.getDireccion().getCodigoPostal()); 
	            pstmt.setString(6, nuevoCliente.getDireccion().getCiudad()); 
	            //Ejecución de la consutla
	            int numeroLineasAfectadas = pstmt.executeUpdate(); 
	            if(numeroLineasAfectadas==0) 
	            { 
	                //error 
	            } 
	            else  
	            { 
	                //éxito (1 línea insertada) 
	                ResultSet rsclavePrimaria = pstmt.getGeneratedKeys(); 
	                //tratamiento de ResultSet para leer la clave primaria en la primera línea y primera columna
	            } 
	            pstmt.close();//cierre implícito del último ResultSet abierto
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
