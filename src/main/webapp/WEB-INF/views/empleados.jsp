<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Empleados</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css'/>">
</head>
<body>
    <main class="container">
        <h1><c:out value="${titulo}"/></h1>
        <c:choose>
            <c:when test="${empty empleados}">
                <p>No se encontraron empleados.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th scope="col">DNI</th>
                            <th scope="col">Nombre</th>
                            <th scope="col">Sexo</th>
                            <th scope="col">Categoría</th>
                            <th scope="col">Años trabajados</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${empleados}" var="empleado">
                            <tr>
                                <td><c:out value="${empleado.dni}"/></td>
                                <td><c:out value="${empleado.nombre}"/></td>
                                <td><c:out value="${empleado.sexo}"/></td>
                                <td><c:out value="${empleado.categoria}"/></td>
                                <td><c:out value="${empleado.anyos}"/></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
        <a class="btn btn-back" href="<c:url value='${volver}'/>">Volver</a>
    </main>
</body>
</html>
