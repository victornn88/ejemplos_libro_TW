<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" errorPage="./PaginaTratamientoDeErrores.jsp" %> 
<!DOCTYPE html> 
<html> 
<head> 
<meta charset="UTF-8"> 
<title>Esta página provoca un error</title> 
</head> 
<body> 
    <p>Se ha producido un error no gestionado por un try/catch:</p> 
    <% 
        String cadena = null; 
        //out.flush();//permite provocar el envío de un inicio de respuesta al cliente 
        out.write(cadena.toUpperCase()); 
    %> 
</body> 
</html>
