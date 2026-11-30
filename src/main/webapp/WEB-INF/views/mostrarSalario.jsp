<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/views/include.jsp" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title><fmt:message key="mostrarSalario.heading"/></title>
  <link rel="stylesheet" href="<c:url value='/css/estilos.css'/>">
</head>
<body>
<div class="contenedor">
  <h1><fmt:message key="mostrarSalario.heading"/></h1>
  <table>
    <tr><th><fmt:message key="empleado.dni"/></th><th><fmt:message key="mostrarSalario.sueldo"/></th></tr>
    <tr><td><c:out value="${dni}"/></td><td><c:out value="${sueldo}"/> €</td></tr>
  </table>
  <button class="btn" type="button" onclick="history.back()"><fmt:message key="boton.volver"/></button>
</div>
</body>
</html>