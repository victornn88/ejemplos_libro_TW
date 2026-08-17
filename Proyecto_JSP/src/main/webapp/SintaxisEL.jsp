<%@page import="fr.ediciones_eni.jakartaee.modelos.Deporte"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Set"%>
<%@page import="java.util.Map"%>
<%@page import="fr.ediciones_eni.jakartaee.modelos.Superficie"%>
<%@page import="java.math.BigInteger"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Presentación de la sintaxis de EL (Expression Language)</title>
</head>
<body>
	<jsp:useBean 
	id="deportePreferido" 
	scope="session" 
	class="fr.ediciones_eni.jakartaee.modelos.Deporte">
			<!-- Inicialización de la propiedad nombre en caso de la creación del JavaBean -->
		<jsp:setProperty name="deportePreferido" property="nombre" value="badminton"/>
	</jsp:useBean>
	
	${deportePreferido.nombre}
	${deportePreferido.nombre='hola'}
	${deportePreferido.identificador=10}
	${deportePreferido.nombre}
	${deportePreferido.identificador}
	${variable=15}
	${variable='hola'}
	${variable.toUpperCase()}
	
	${paramValues["test"][0]}
	${paramValues.test[0]}
	
	<%
		String toto="ee";
	%>
	${pepito}
	
	${v=(x,y)->x+y}
	${v(3,4)}
	
	<%
		pageContext.setAttribute("i", 12);
		pageContext.setAttribute("j", -13);
		BigInteger bi = BigInteger.valueOf(14);
		pageContext.setAttribute("k", bi);
		BigInteger bi2 = BigInteger.valueOf(-15);
		pageContext.setAttribute("l", bi2);
		pageContext.setAttribute("cadena1", "hola");
		pageContext.setAttribute("var1", null);
		pageContext.setAttribute("var2", null);
		request.setAttribute("superficie", Superficie.PARQUET);
		List<Deporte> deportes = new ArrayList<>();
		deportes.add(new Deporte("squash",2));
		deportes.add(new Deporte("bad",10));
		pageContext.setAttribute("losDeportes", deportes);
	%>
	${printer.print('aaaaaa') }
	${-i}
	${-j}
	${-k}
	${-l}
	${cadena1+=" a todos"}
	${i=10;j=15}
	${i}
	${var1==var2}
	${requestScope.superficie=='HORMIGON' }
	${booleen=Integer.MAX_VALUE }
	${booleen }
	${miLista=[1,2,3]}
	${miSet={1,2,3}}
	${miMap={'a':1,'b':2,'c':3}}
	${listaMixta=[1,'uno',['badminton','Tenis','Squash']]}
	${miMap.get('a') }
	${miMap['a'] }
	${miSet.toArray()[0]}
	<%-- 	${miMap.value('a')} --%>
	${pageScope.losDeportes.stream().map(s->s.nombre).toList()[0]}
	${pageScope.losDeportes.stream().sorted((s1,s2)->s1.nombre.compareTo(s2.nombre)).toList()[0].nombre}
	${pageScope.losDeportes.stream().max((s1,s2)->s1.numeroJugadores-s2.numeroJugadores).get().nombre}
	</body>
</html>