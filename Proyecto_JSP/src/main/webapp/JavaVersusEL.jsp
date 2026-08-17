<%@page import="fr.ediciones_eni.jakartaee.modelos.Direccion"%> 
<%@page import="fr.ediciones_eni.jakartaee.modelos.Cliente"%> 
<%@ page language="java" contentType="text/html; charset=UTF-8" 
    pageEncoding="UTF-8"%> 
<!DOCTYPE html> 
<html> 
<head> 
<meta charset="UTF-8"> 
<title>Java versus EL</title> 
</head> 
<body> 
    <h1>Visualización del cliente usando Java</h1> 
    <% 
        Cliente cliente = (Cliente)session.getAttribute("unCliente"); 
        if(cliente!=null) 
        { 
    %> 
            Nombre:<%=cliente.getNombre()%><br/> 
            Apellido: <%=cliente.getApellido()%><br/> 
            E-mail: <%=cliente.getEmail() %><br/> 
            <% 
                if(cliente.getDireccion()!=null) 
                { 
                    Direccion direccion = cliente.getDireccion(); 
            %> 
                    Calle: <%=direccion.getCalle()%><br/> 
                    CodigoPostal: <%=direccion.getCodigoPostal()%><br/> 
                    Ciudad: <%=direccion.getCiudad() %><br/> 
            <% 
                } 
            %> 
    <% 
        } 
    %> 
     
     
    <h1>Visualización del cliente usando EL</h1> 
    Nombre: ${sessionScope.unCliente.nombre }<br/> 
    Apellido: ${sessionScope.unCliente.apellido }<br/> 
    E-mail: ${sessionScope.unCliente.email }<br/> 
    Calle: ${sessionScope.unCliente.direccion.calle }<br/> 
    CodigoPostal: ${sessionScope.unCliente.direccion.codigoPostal }<br/> 
    Ciudad: ${sessionScope.unCliente.direccion.ciudad }<br/> 
     
</body> 
</html>
