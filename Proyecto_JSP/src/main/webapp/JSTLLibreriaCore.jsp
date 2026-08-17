<%@page import="fr.ediciones_eni.jakartaee.modelos.Deporte"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="fr.ediciones_eni.jakartaee.modelos.Direccion"%>
<%@page import="fr.ediciones_eni.jakartaee.modelos.Cliente"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>La librería JTSL core</title>
</head>
<body>
	<%
			//Creación de un cliente
			Cliente cliente = new Cliente("Thierry", "RICHARD", new Direccion("calle de la República, 7", 35000, "RENNES"), null);
			//Cliente cliente = new Cliente("Thierry", "RICHARD", null, "suemail@sudominio.es");
			
			//Ubicación del cliente en sesión
			request.getSession().setAttribute("unCliente", cliente);
			
			//Creación de una lista de deportes
			List<Deporte> deportes = new ArrayList<>();
			deportes.add(new Deporte("Badminton",2));
			deportes.add(new Deporte("Tenis",2));
			deportes.add(new Deporte("Padel",4));
	
			//Ubicación de la lista como atributo de consulta
			request.setAttribute("deportes", deportes);
			
	%>
	
	<c:set target="${sessionScope.unCliente}" property="email" value="suemail@sudominio.com"></c:set>
	<c:out value="${sessionScope.unCliente.email}" default="sin e-mail"></c:out>
	
	<br/>
	
	<c:if test="${empty sessionScope.unCliente.email}">
		El e-mail es obligatorio
	</c:if>
	
	<br/>
	
	<c:choose>
		<c:when test="${empty sessionScope.unCliente.nombre}">
			Le nom n'est pas renseigné
		</c:when>
		<c:when test="${empty sessionScope.unCliente.apellido}">
			Le prénom n'est pas renseigné
		</c:when>
		<c:when test="${empty sessionScope.unCliente.email}">
			El e-mail no se ha indicado
		</c:when>
		<c:otherwise>
			Todo se ha indicado
		</c:otherwise>
	</c:choose>
	
	<br/>
	
	<c:forEach var="deporte" items="${requestScope.deportes}">
		El deporte ${deporte.nombre} se juega con ${deporte.numeroJugadores}<br/>
	</c:forEach>
	
	<br/>
	
	<c:set var="cadenaDeDeporte" value="Badminton,Squash;Tenis"></c:set>
	<c:forTokens var="nombreDeporte" items="${cadenaDeDeporte}" delims=";,">
		Un Deporte: ${nombreDeporte}<br/>
	</c:forTokens>
	
	<br/>
	
	<c:url value="/index.html" var="urlReescrita" scope="page"></c:url>
	<c:out value="${pageScope.urlReescrita}"/>
	
</body>
</html>