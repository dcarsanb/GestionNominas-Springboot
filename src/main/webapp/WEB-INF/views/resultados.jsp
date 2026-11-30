<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/views/include.jsp" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title><fmt:message key="resultados.heading"/></title>
  <link rel="stylesheet" href="<c:url value='/css/estilos.css'/>">
</head>
<body>
<div class="contenedor">
  <h1><fmt:message key="resultados.heading"/></h1>
  <c:choose>
    <c:when test="${empty lista}"><p class="aviso"><fmt:message key="resultados.vacio"/></p></c:when>
    <c:otherwise>
      <table>
        <tr>
          <th><fmt:message key="empleado.nombre"/></th>
          <th><fmt:message key="empleado.dni"/></th>
          <th><fmt:message key="empleado.sexo"/></th>
          <th><fmt:message key="empleado.categoria"/></th>
          <th><fmt:message key="empleado.anyos.corto"/></th>
          <th><fmt:message key="tabla.accion"/></th>
        </tr>
        <c:forEach var="e" items="${lista}">
          <c:url var="urlEditar" value="/editar.htm">
            <c:param name="dni" value="${e.dni}"/>
          </c:url>
          <tr>
            <td><c:out value="${e.nombre}"/></td>
            <td><c:out value="${e.dni}"/></td>
            <td><c:out value="${e.sexo}"/></td>
            <td><c:out value="${e.categoria}"/></td>
            <td><c:out value="${e.anyos}"/></td>
            <td><a href="${urlEditar}"><fmt:message key="accion.editar"/></a></td>
          </tr>
        </c:forEach>
      </table>
    </c:otherwise>
  </c:choose>
  <button class="btn" type="button" onclick="history.back()"><fmt:message key="boton.volver"/></button>
</div>
</body>
</html>