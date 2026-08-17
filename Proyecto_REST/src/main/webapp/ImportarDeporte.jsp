<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Importar un deporte con un formato CSV</title>
</head>
<body>
	<form action="<%=request.getContextPath()%>/REST/Deportes/ImportCSV" method="post"> 
	    <p>Importar un deporte en formato CSV: nombre;número de jugadores</p> 
	    <label for="csv">CSV :</label> 
	    <input type="text" name="csv" id="csv"/><br/> 
	    <input type="submit" value="Validar"> 
	</form>
</body>
</html>