<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>  
<%@ page isErrorPage="true" %>


<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Detalle del Artista</title>
        <link rel="stylesheet" href="/css/styles.css">
    </head>
    <body>
        <h1>Detalle del Artista</h1>
        
        <p><strong>Nombre:</strong> ${artista.nombre}</p>
        <p><strong>Apellido:</strong> ${artista.apellido}</p>
        <p><strong>Biografía:</strong> ${artista.biografia}</p>
        
        <h2>Canciones:</h2>
        <ul>
            <c:forEach var="cancion" items="${artista.canciones}">
                <li>${cancion.titulo}</li>
            </c:forEach>
        </ul>
        
        <a href="/artistas">Volver a lista de artistas</a>
    </body>
</html>