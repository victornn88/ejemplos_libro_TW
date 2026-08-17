package fr.ediciones_eni.jakartaee.filtros;

import java.io.IOException;

import jakarta.servlet.DispatcherType;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.http.HttpServletRequest;

/**
 * Servlet Filter implementation class FiltroLogAcceso
 */
@WebFilter(description="Filtro que permite hacer logs de acceso", 
			filterName="FiltroAcceso", 
			initParams = { 
			        @WebInitParam(name="autor",value="Thierry") 
			}, 
			urlPatterns = {  
			        "/*"  
			}, 
			servletNames = { 
			        "MyServlet" 
			}, 
			dispatcherTypes = { 
			    DispatcherType.REQUEST,  
			    DispatcherType.FORWARD,  
			    DispatcherType.INCLUDE, 
			    DispatcherType.ERROR 
			}) 

public class FiltroLogAcceso implements Filter {

	private String autor; 
    /**
     * Default constructor. 
     */
    public FiltroLogAcceso() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Filter#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
	}

	/**
	 * @see Filter#doFilter(ServletRequest, ServletResponse, FilterChain)
	 */
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		// Su código aquí
		System.out.println("Paso del filtro");
		HttpServletRequest requestHttp = (HttpServletRequest) request; 
	    System.out.println("Acceso desde " + request.getRemoteAddr() +" a la URL " + request.getServletContext().getContextPath()); 

		// Transmisión de la consulta a lo largo de la cadena de filtros 
        //hasta alcanzar el recurso solicitado
		chain.doFilter(request, response);
	}

	/**
	 * @see Filter#init(FilterConfig)
	 */
	public void init(FilterConfig fConfig) throws ServletException {
		//Permite leer los parametros de instanción
		this.autor = fConfig.getInitParameter("autor"); 
	}

}
