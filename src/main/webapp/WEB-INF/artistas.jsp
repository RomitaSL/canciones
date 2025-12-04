<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Lista de Artistas</title>
        <link rel="stylesheet" href="/css/styles.css">
    </head>
    <body>
        <h1>Lista de Artistas</h1>
        <ul>
            <c:forEach var="artista" items="${listaArtistas}">
                <li>
                    <a href="/artistas/detalle/${artista.idArtista}">
                        ${artista.nombre} ${artista.apellido}
                    </a>
                </li>
            </c:forEach>
        </ul>
        <a href="/artistas/formulario/agregar"> + Agregar Artista</a>
        <br>
        <a href="/canciones">Ir a canciones</a>
    </body>
</html>