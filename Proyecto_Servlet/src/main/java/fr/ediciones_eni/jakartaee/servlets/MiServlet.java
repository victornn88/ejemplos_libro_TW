package fr.ediciones_eni.jakartaee.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class MiServlet
 */
@WebServlet(description="Mi primer servlet", 
					name="MiServlet", 
					value={"/iaServlet","/OtraUrl/*"},
					initParams={@WebInitParam(description="un argumento",name =  "autor", value = "Thierry")}) 
public class MiServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	//Atención: las variables miembro se comparten entre todos los threads 
    private String autor; 

    /**
     * Default constructor. 
     */
    public MiServlet() {
        super();
    }
    
    @Override 
    public void init() throws ServletException { 
        System.out.println("Llamada del método init del servlet"); 
        this.autor = this.getInitParameter("autor"); 
        System.out.println("Initialización de la variable autor con "+this.autor);
    } 
    
    @Override 
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { 
        System.out.println("Llamada del método service del servlet"); 
        super.service(req, resp); 
    } 
     
    @Override 
    public void destroy() { 
        System.out.println("Llamada del método destroy del servlet"); 
        super.destroy(); 
    } 



	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("Llamada del método doGet del servlet"); 
        System.out.println(); 
        response.getWriter().append("Served at: ").append(request.getContextPath()); 
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
