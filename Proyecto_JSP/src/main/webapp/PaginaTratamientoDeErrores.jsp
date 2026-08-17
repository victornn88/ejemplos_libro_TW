<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true"%> 
<!DOCTYPE html> 
<html> 
<head> 
<meta charset="UTF-8"> 
<title>Esta página trata los errores</title> 
</head> 
<body> 
    <h1>Se ha producido un error</h1> 
    <p> 
        <%=exception.getClass().getName()%> 
    </p> 
    <p> 
        <%=exception.getMessage()%> 
    </p> 
    <p> 
        Por favor, pulse el enlace para continuar <a href="<%=request.getContextPath()%>/index.html">Pulse aquí</a> 
    </p> 
</body> 
</html>
