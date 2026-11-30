<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Error de consulta</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css'/>">
</head>
<body>
    <main class="container">
        <h1>Error de consulta</h1>
        <p role="alert"><c:out value="${mensaje}"/></p>
        <a class="btn btn-back" href="<c:url value='/'/>">Volver al inicio</a>
    </main>
</body>
</html>
