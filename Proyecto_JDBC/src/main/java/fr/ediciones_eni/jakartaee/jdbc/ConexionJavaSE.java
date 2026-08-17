package fr.ediciones_eni.jakartaee.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionJavaSE {

	public static void main(String[] args) {
		String url ="jdbc:mysql://localhost/demo_jakarta"; 
	    try  
	    { 
	    	Connection cnx = DriverManager.getConnection(url,"mysqluser", "Pa$$w0rd"); 
	        System.out.println("La conexión está " + (cnx.isClosed()?"cerrada":"abierta")); 
	        cnx.close(); 
	    }  
	    catch (SQLException e)  
	    { 
	        System.out.println("Se ha producido un error durante la conexion:"); 
	        System.out.println(e.getMessage()); 
	        e.printStackTrace(); 
	    } 

	}

}
