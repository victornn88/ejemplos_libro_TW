package fr.ediciones_eni.jakartaee.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.AsyncContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class UnServletAsincrono
 */
@WebServlet(value="/UnServletAsincrono", asyncSupported = true)
public class UnServletAsincrono extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public UnServletAsincrono() {
        // TODO Auto-generated constructor stub
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException  
    { 
        System.out.println("El procesamiento que sigue se va a hacer de manera asíncrona"); 
        //Obtención de un contexto asíncrono
        //para hacer el procesamiento en back
        final AsyncContext contextoAsincrono = request.startAsync(); 
        //Lanzamiento del procesamientio asíncrono
        //con el método start 
        contextoAsincrono.start( 
            new Runnable()  
            { 
                @Override 
                public void run()  
                { 
                	//Este método debe contener el procesamiento a realizar de manera asíncrona
                	HttpServletRequest request = (HttpServletRequest)contextoAsincrono.getRequest(); 
                	HttpServletResponse response = (HttpServletResponse)contextoAsincrono.getResponse(); 
                	System.out.println("     Inicio de la realización del procesamientoi asíncrono que dura un determinado tiempo"); 
	                try  
	                { 
	                    Thread.sleep(3000); 
	                    response.setStatus(HttpServletResponse.SC_OK); 
	                    response.setContentType("text/plain"); 
	                    PrintWriter pw = response.getWriter(); 
	                    pw.println("Tratamiento asíncrono"); 
	                    pw.close(); 
	                }  
	                catch (InterruptedException |  
	                    IOException e)  
	                { 
	                    e.printStackTrace(); 
	                } 
	                System.out.println("     Fin del procesamiento asíncrono"); 
	                //Notificación del final del procesamiento que llama al método completo 
	                //La respuesta se envía al cliente 
	                contextoAsincrono.complete(); 
            } 
        }); 
        System.out.println("Fin del tratamiento de la consulta, un procesamiento asíncrono se ha lanzado"); 
        System.out.println("El thread ya está listo para procesar otra consulta cliente"); 
    } 
 
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException  
    { 
        doGet(request, response); 
    } 


}
