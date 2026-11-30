<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true"%>
<%@ include file="/WEB-INF/views/include.jsp" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title><fmt:message key="error.heading"/></title>
  <link rel="stylesheet" href="<c:url value='/css/estilos.css'/>">
</head>
<body>
<div class="contenedor">
  <h1><fmt:message key="error.heading"/></h1>
  <p class="error">
    <c:choose>
      <c:when test="${empty mensaje}"><fmt:message key="error.generico"/></c:when>
      <c:otherwise><c:out value="${mensaje}"/></c:otherwise>
    </c:choose>
  </p>
  <button class="btn" type="button" onclick="history.back()"><fmt:message key="boton.volver"/></button>
</div>
</body>
</html>