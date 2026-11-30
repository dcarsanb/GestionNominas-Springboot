<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/views/include.jsp" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title><fmt:message key="salario.heading"/></title>
  <link rel="stylesheet" href="<c:url value='/css/estilos.css'/>">
</head>
<body>
<div class="contenedor">
  <h1><fmt:message key="salario.heading"/></h1>
  <form action="<c:url value='/salario.htm'/>" method="post">
    <label><fmt:message key="salario.dni"/>: <input type="text" name="dni" maxlength="9" required></label>
    <button class="btn" type="submit"><fmt:message key="boton.consultar"/></button>
  </form>
  <button class="btn secundario" type="button" onclick="history.back()"><fmt:message key="boton.volver"/></button>
</div>
</body>
</html>