package fr.ediciones_eni.jakartaee.jdbc;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.Statement;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import javax.sql.DataSource;


/**
 * Servlet implementation class TestSQLWarning
 */
@WebServlet("/TestSQLWarning")
public class TestSQLWarning extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TestSQLWarning() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/plain"); 
	    Context context;
		try 
		{
			context = new InitialContext();
			DataSource dataSource = (DataSource) context.lookup("java:comp/env/jdbc/pool_bdd_jdbc");
			try(Connection cnx = dataSource.getConnection())
			{
				out.println("La conexión está " + (cnx.isClosed()?"cerrada":"abierta"));
				Statement stmt = cnx.createStatement();
				int numLineasAfectadas = stmt.executeUpdate("insert into TESTS values('un valor demasiado largo para el champo, se va a cortar')");
				out.println(numLineasAfectadas + " línea(s) creada(s)");
				SQLWarning advertencia = stmt.getWarnings();
				if(advertencia!=null)
				{
					out.print("Advertencia: "+advertencia.getMessage());
					while((advertencia = advertencia.getNextWarning()) !=null)
					{
						out.print("Advertencia: "+advertencia.getMessage());
					}
				}
			} catch (SQLException e) {
				out.println("Se ha producido un error durante el uso de la base de datos:");
				out.println(e.getClass().getName());
				out.println(e.getMessage());
				e.printStackTrace();
			}
		} 
		catch (NamingException e1) {
			e1.printStackTrace();
		}
		out.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

	}

}
