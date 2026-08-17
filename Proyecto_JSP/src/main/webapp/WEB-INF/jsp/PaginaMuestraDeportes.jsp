<%@page import="fr.ediciones_eni.jakartaee.modelos.Deporte"%> 
<%@page import="java.util.List"%> 
<%@ page language="java" contentType="text/html; charset=UTF-8" 
    pageEncoding="UTF-8"%> 
<!DOCTYPE html> 
<html> 
<head> 
<meta charset="UTF-8"> 
<title>Lista de los deportes</title> 
</head> 
<body> 
	<!-- Inclusión dinámica -->
	<jsp:include page="/WEB-INF/fragments/Cabecera.jsp">
		<jsp:param name="origen" value="PaginaMuestraDeportes"/>
	</jsp:include> 
	
    <p>Esta es una lista desplegable que muestra los deportes</p> 
     
    <% 
        List<Deporte> deportes = (List<Deporte>)request. 
                        getAttribute("listeDeportes"); 
    %> 
     
     
    <% 
        if(deportes!=null) 
        { 
    %> 
            <select> 
                <%  
                    for(Deporte deporte:deportes) 
                    { 
                %> 
                        <option> 
                        <%=deporte.getNombre()%> 
                        </option> 
                <% 
                    } 
                %> 
            </select> 
    <% 
        } 
        else 
        { 
    %> 
            <P>No hay deportes disponibles</p> 
    <% 
        } 
    %> 
    
    <!-- Inclusión dinámica -->
    <%@include file="../fragments/PieDePagina.html" %> 
    
</body> 
</html>
