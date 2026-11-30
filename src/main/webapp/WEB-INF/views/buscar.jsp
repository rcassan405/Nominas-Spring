<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Buscar empleados</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css'/>">
</head>
<body>
    <main class="container">
        <h1>Buscar empleados</h1>
        <c:if test="${not empty mensaje}">
            <p role="alert"><c:out value="${mensaje}"/></p>
        </c:if>
        <form action="<c:url value='/empleados/resultados'/>" method="get">
            <div class="form-group">
                <label for="dni">DNI</label>
                <input id="dni" name="dni" value="<c:out value='${param.dni}'/>">
            </div>
            <div class="form-group">
                <label for="nombre">Nombre</label>
                <input id="nombre" name="nombre" value="<c:out value='${param.nombre}'/>">
            </div>
            <div class="form-group">
                <label for="sexo">Sexo</label>
                <select id="sexo" name="sexo">
                    <option value="">Todos</option>
                    <option value="M" ${param.sexo eq 'M' ? 'selected' : ''}>Masculino (M)</option>
                    <option value="F" ${param.sexo eq 'F' ? 'selected' : ''}>Femenino (F)</option>
                </select>
            </div>
            <div class="form-group">
                <label for="categoria">Categoría</label>
                <input type="number" id="categoria" name="categoria" min="1" max="10" value="<c:out value='${param.categoria}'/>">
            </div>
            <div class="form-group">
                <label for="anyos">Años trabajados</label>
                <input type="number" id="anyos" name="anyos" min="0" value="<c:out value='${param.anyos}'/>">
            </div>
            <button class="btn" type="submit">Buscar</button>
        </form>
        <a class="btn btn-back" href="<c:url value='/'/>">Volver al inicio</a>
    </main>
</body>
</html>
