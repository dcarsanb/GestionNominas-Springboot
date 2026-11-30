<%@ include file="/WEB-INF/views/include.jsp" %>

<%-- Redirigimos porque el welcome-file no puede ser una URL virtual (la atiende el DispatcherServlet). --%>
<c:redirect url="/inicio.htm"/>