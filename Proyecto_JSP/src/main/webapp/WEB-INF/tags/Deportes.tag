<%@ tag language="java" pageEncoding="UTF-8"%> 
<%@ attribute name="listaDeportes" required="true" type="java.util.List" %> 
<%@ attribute name="retorno" rtexprvalue="false" required="true"  
type="java.lang.String"  
    description="nombre de la variable a valorizar con el número de deportes" %> 
 
<%@ variable name-from-attribute="retorno" alias="numeroDeportes" 
variable-class="java.lang.Integer" scope="AT_END"%> 
 
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%> 
<h1>Lista de los deportes</h1> 
<ul> 
    <c:forEach items="${listaDeportes}" var="deporte"> 
        <li>${deporte}</li> 
    </c:forEach> 
    <c:set var="numeroDeportes" value="${listaDeportes.size()}"></c:set> 
    <jsp:doBody></jsp:doBody> 
</ul>
