<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/views/include.jsp" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title><fmt:message key="editar.heading"/></title>
  <link rel="stylesheet" href="<c:url value='/css/estilos.css'/>">
</head>
<body>
<div class="contenedor">
  <h1><fmt:message key="editar.heading"/></h1>
  <form:form method="post" modelAttribute="empleado">
    <label><fmt:message key="empleado.dni"/>: <form:input path="dni" readonly="true"/></label>
    <label><fmt:message key="empleado.nombre"/>: <form:input path="nombre" required="true"/>
      <form:errors path="nombre" cssClass="error"/></label>
    <label><fmt:message key="empleado.sexo"/>:
      <form:select path="sexo">
        <form:option value="M" label="M"/>
        <form:option value="F" label="F"/>
      </form:select>
    </label>
    <label><fmt:message key="empleado.categoria"/>: <form:input path="categoria" type="number" min="1" max="10" required="true"/>
      <form:errors path="categoria" cssClass="error"/></label>
    <label><fmt:message key="empleado.anyos"/>: <form:input path="anyos" type="number" min="0" required="true"/>
      <form:errors path="anyos" cssClass="error"/></label>
    <p class="aviso"><fmt:message key="editar.aviso"/></p>
    <button class="btn" type="submit"><fmt:message key="boton.guardar"/></button>
  </form:form>
  <button class="btn secundario" type="button" onclick="history.back()"><fmt:message key="boton.volver"/></button>
</div>
</body>
</html>