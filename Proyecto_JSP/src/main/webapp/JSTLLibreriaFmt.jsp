<%@page import="java.util.Date"%>
<%@page import="jakarta.servlet.jsp.jstl.core.Config"%>
<%@page import="jakarta.servlet.jsp.jstl.fmt.LocalizationContext"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>La librería JSTL fmt</title>
</head>
<body>	
	<h2>
		Mensaje utilizando el atributo Accept-Language del navegador <br/>
		${header["Accept-Language"]}
	</h2>
	<fmt:setBundle basename="recursos"/>
	<fmt:mensaje key="msj_hola"/>
	
	<h2>Mensaje forzando el Locale a fr-FR</h2>	
	<fmt:setLocale value="fr-FR"/>
	<fmt:bundle basename="recursos" prefix="msj_">
		<fmt:mensaje key="hola"/>
	</fmt:bundle>
	
	<h2>Mensaje forzando el Locale a en-US</h2>	
	<fmt:setLocale value="en-US"/>
	<fmt:setBundle basename="recursos" var="r"/>
	<fmt:mensaje key="msj_hola" bundle="${r}"/>
	
	<h2>Mensaje forzando el Locale a en</h2>	
	<fmt:setLocale value="en"/>
	<fmt:setBundle basename="recursos"/>
	<fmt:mensaje key="msj_hola"/>
	
	
	<h2>Mensaje forzando el Locale a ch</h2>	
	<fmt:setLocale value="ch"/>
	<fmt:setBundle basename="recursos"/>
	<fmt:mensaje key="msj_hola"/>

	<h1>Forzar el Locale por defecto a en-US</h1>
<%
	Config.set(request.getServletContext(), Config.FMT_FALLBACK_LOCALE, "en-US");
%>

	<h2>Mensaje forzando el Locale a ch</h2>	
	<fmt:setLocale value="ch"/>
	<fmt:setBundle basename="recursos"/>
	<fmt:mensaje key="msj_hola"/>

<%
	Config.remove(request.getServletContext(), Config.FMT_FALLBACK_LOCALE);
%>

	<h1>Mensaje parametrizado</h1>
	<fmt:setLocale value="${requestContext.locale.language}"/>
	<fmt:setBundle basename="recursos"/>
	<fmt:mensaje key="msj_adios">
		<fmt:param value="a todos"></fmt:param>
	</fmt:mensaje>
	
	
	<h1>Gestión de las fechas</h1>
	
	<%
		pageContext.setAttribute("ahora", new Date());
	%>
	<fmt:timeZone value="GMT+1">
		Ahora en París: <fmt:formatDate value="${ahora}" type="both" dateStyle="long"/>
	</fmt:timeZone>
	<br/>
	<fmt:timeZone value="America/New_York">
		Ahora en New York : <fmt:formatDate value="${ahora}" type="both" dateStyle="long"/>
	</fmt:timeZone>
	<br/>
	<fmt:setTimeZone value="Asia/Tokyo" var="HusoTokio" scope="request"/>
	Ahora en Tokyo : <fmt:formatDate value="${ahora}" type="both" dateStyle="long" timeZone="${HusoTokio}"/>
	
	
	<h1>Gestión de números</h1>
	
	<fmt:formatNumber
		value="1234.5678"
		type="number"
		maxFractionDigits="2"
		minIntegerDigits="3">
	</fmt:formatNumber>
	<br/>
	<fmt:formatNumber
		value="1234.5678"
		type="currency"
		currencyCode="GBP"
		currencySymbol="£"
		maxFractionDigits="2"
		minIntegerDigits="5">
	</fmt:formatNumber>
	<br/>
	<fmt:formatNumber
		value="1234.5678"
		type="percent">
	</fmt:formatNumber>
	<br/>
</body>
</html>