<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Gestión de nóminas</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css'/>">
</head>
<body>
    <main class="container">
        <h1>Gestión de nóminas</h1>
        <ul class="nav-menu">
            <li><a class="btn" href="<c:url value='/empleados'/>">Mostrar empleados</a></li>
            <li><a class="btn" href="<c:url value='/salarios'/>">Consultar salario</a></li>
            <li><a class="btn" href="<c:url value='/empleados/buscar'/>">Buscar empleados</a></li>
        </ul>
    </main>
</body>
</html>
