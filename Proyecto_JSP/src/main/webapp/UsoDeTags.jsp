<%@page import="java.util.ArrayList"%>
<%@page import="fr.ediciones_eni.jakartaee.modelos.Deporte"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="misTags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Uso de los tags</title>
</head>
<body>
<%-- 	<misTags:Deportes></misTags:Deportes> --%>
	<% 
        List<String> deportes = new ArrayList<>(); 
        deportes.add("Badminton"); 
        deportes.add("Squash"); 
        deportes.add("Tenis"); 
        pageContext.setAttribute("deportes", deportes); 
    %> 
    <misTags:Deportes listaDeportes="${pageScope.deportes}" retorno="NM_DEPORTES"></misTags:Deportes> 
    número: ${NM_DEPORTES} 

</body>
</html>