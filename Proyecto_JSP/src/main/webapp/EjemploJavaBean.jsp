<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Ejemplo uso de los JavaBean</title>
</head>
<body>
	<!-- 
		Déclaración del JavaBean de tipo Deporte
		Se buscará en la sesión antes de una eventual creación 
	-->
	<jsp:useBean 
	id="deportePreferido" 
	scope="session" 
	class="fr.ediciones_eni.jakartaee.modelos.Deporte">
			<!-- Inicialización de la propiedad nombre en caso de creación del JavaBean -->
<%-- 		<jsp:setProperty name="deportePreferido" property="nombre" value="badminton"/> --%>
	</jsp:useBean>
		
		<!-- Aplicación del valor squash a la propiedad nombre -->
<%-- 	<jsp:setProperty name="deportePreferido" property="nombre" value="squash"/> --%>
	
	<!-- Aplicación de un valor dinámico a la propiedad nombre -->
	<% 
	//...
	String variableDeporte="padel";
	//...
	%>
	<jsp:setProperty 
		name="deportePreferido" 
		property="nombre" 
		value="<%=variableDeporte%>"/>
	
	<!-- Lectura y visualización de la propiedad nombre en la respuesta -->
	<jsp:getProperty name="deportePreferido" property="nombre" />
</body>
</html>