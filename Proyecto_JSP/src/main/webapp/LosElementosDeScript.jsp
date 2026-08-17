<%@page import="java.util.Random"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- Esta página permite entender el funcionamiento de los elementos de script --%>
<%! 
      //Declaraciones de las variables miembro y métodos 
      private int contador = 0; 
      
     private void incrementar() 
     { 
         this.contador++; 
     } 
%> 

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Los elementos de script</title>
</head>
<body>
	<% 
        this.contador=0; 
        Random rd = new Random(); 
        int numeroLlamadas = rd.nextInt(21); 
        for(int i= 0;i< numeroLlamadas; i++) 
        { 
            this.incrementar(); 
        } 
    %> 
     
    <% 
        if(this.contador>10) 
        { 
    %> 
        <p>El contador es mayor que 10. Vale <%=contador %></p> 
    <%         
        } 
        else 
        { 
    %> 
        <p>El contador no es mayor que 10. Vale <%=contador %></p> 
    <% 
        } 
    %> 

</body>
</html>