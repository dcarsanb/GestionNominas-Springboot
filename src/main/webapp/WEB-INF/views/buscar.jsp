<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/views/include.jsp" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title><fmt:message key="buscar.heading"/></title>
  <link rel="stylesheet" href="<c:url value='/css/estilos.css'/>">
</head>
<body>
<div class="contenedor">
  <h1><fmt:message key="buscar.heading"/></h1>
  <p><fmt:message key="buscar.ayuda"/></p>
  <form action="<c:url value='/buscar.htm'/>" method="post">
    <label><fmt:message key="empleado.nombre"/>: <input type="text" name="nombre"></label><br />
    <label><fmt:message key="empleado.dni"/>: <input type="text" name="dni"></label><br />
    <label><fmt:message key="empleado.sexo"/>: <input type="text" name="sexo" maxlength="1"></label><br />
    <label><fmt:message key="empleado.categoria"/>: <input type="text" name="categoria"></label><br />
    <label><fmt:message key="empleado.anyos"/>: <input type="text" name="anyos"></label>
    <button class="btn" type="submit"><fmt:message key="boton.buscar"/></button>
  </form>
  <button class="btn secundario" type="button" onclick="history.back()"><fmt:message key="boton.volver"/></button>
</div>
</body>
</html>