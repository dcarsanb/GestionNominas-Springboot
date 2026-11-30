<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/views/include.jsp" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title><fmt:message key="inicio.title"/></title>
    <link rel="stylesheet" href="<c:url value='/css/estilos.css'/>">
</head>
<body>
<div class="contenedor">
    <h1><fmt:message key="inicio.heading"/></h1>
    <nav class="menu">
        <ul>
            <li><a href="<c:url value='/listar.htm'/>"><fmt:message key="inicio.listar"/></a></li>
            <li><a href="<c:url value='/salario.htm'/>"><fmt:message key="inicio.salario"/></a></li>
            <li><a href="<c:url value='/buscar.htm'/>"><fmt:message key="inicio.buscar"/></a></li>
        </ul>
    </nav>
</div>
</body>
</html>