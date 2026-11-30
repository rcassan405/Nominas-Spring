<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Consultar salario</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css'/>">
</head>
<body>
    <main class="container">
        <h1>Consultar salario</h1>
        <form action="<c:url value='/salarios/consulta'/>" method="get">
            <div class="form-group">
                <label for="dni">DNI del empleado</label>
                <input id="dni" name="dni" required value="<c:out value='${dni}'/>">
            </div>
            <button class="btn" type="submit">Consultar</button>
        </form>
        <c:if test="${not empty mensaje}">
            <p role="alert"><c:out value="${mensaje}"/></p>
        </c:if>
        <c:if test="${sueldo ne null}">
            <fmt:setLocale value="es_ES"/>
            <p>Salario de <strong><c:out value="${dni}"/></strong>:
                <fmt:formatNumber value="${sueldo}" type="currency" currencyCode="EUR"/>
            </p>
        </c:if>
        <a class="btn btn-back" href="<c:url value='/'/>">Volver al inicio</a>
    </main>
</body>
</html>
