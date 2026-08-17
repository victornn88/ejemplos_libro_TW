<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Agregar un deporte</title>
<body>
	<form action="<%=request.getContextPath()%>/REST/Deportes" method="post"> 
	    <p>Agregar un deporte</p> 
	    <label for="nom">Nombre:</label> 
	    <input type="text" name="nombre" id="nombre"/><br/> 
	    <label for="numeroJugadores">Número de jugadores:</label> 
	    <input type="text" name="numeroJugadores" id="numeroJugadores"/><br/> 
	    <input type="submit" value="Validar"> 
	</form>
</body>
</html>