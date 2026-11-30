<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/views/include.jsp" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title><fmt:message key="mensaje.heading"/></title>
  <link rel="stylesheet" href="<c:url value='/css/estilos.css'/>">
</head>
<body>
<div class="contenedor">
  <h1><fmt:message key="mensaje.heading"/></h1>
  <p class="ok"><c:out value="${mensaje}"/></p>
  <a class="btn" href="<c:url value='/inicio.htm'/>"><fmt:message key="boton.menu"/></a>
  <button class="btn secundario" type="button" onclick="history.back()"><fmt:message key="boton.volver"/></button>
</div>
</body>
</html>