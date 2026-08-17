package fr.ediciones_eni.jakartaee.jdbc;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import fr.ediciones_eni.jakartaee.modelos.Direccion;
import fr.ediciones_eni.jakartaee.modelos.Cliente;

/**
 * Servlet implementation class TestSQLException
 */
@WebServlet("/TestSQLException")
public class TestSQLException extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TestSQLException() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		try {
			Context context = new InitialContext();
			DataSource dataSource = (DataSource) context.lookup("java:comp/env/jdbc/pool_bdd_jdbc");
			try(Connection cnx = dataSource.getConnection())
			{
				String sql = "insert into mensajes(fecha_escritura,mensaje,identificador_cliente) values (?,?,?);";
				PreparedStatement pstmt = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
				//Asignación de los valores
				pstmt.setDate(1, new java.sql.Date(new Date().getTime()));
				pstmt.setString(2, "un mensaje");
				pstmt.setInt(3, 999);//número de un cliente no existe
				//Ejecución de la consulta
				int numeroLineasAfectadas = pstmt.executeUpdate();
				//...
				pstmt.close();//cierre implícito del último ResultSet abierto
			}
		}
		catch(NamingException e)
		{
			out.println("Se ha producido un error durante  rl accèso a la base de datos:");
			out.println(e.getMessage());
			e.printStackTrace();
		}
		catch (SQLException e) {
			//test de la presencia del nombre de la clave extranjera en el mensaje
			if(e.getMessage().contains("FK_MENSAJES_CLIENTES"))
			{
				out.println("El cliente no existe");
			}
			else
			{
				out.println("Se ha producido un error durante  rl accèso a la base de datos:");
				out.println(e.getMessage());
			}
			e.printStackTrace();
		}
		out.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
