<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>   
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Agregar Canción</title>
    <link rel="stylesheet" href="/css/styles.css">
</head>
<body>
    <div>
        <h1>Agregar Nueva Canción</h1>
        
        <form:form action="/canciones/procesa/agregar" method="POST" modelAttribute="cancion">
            
            <div>
                <form:label path="titulo">Título:</form:label>
                <form:input path="titulo" type="text"/>
                <form:errors path="titulo"/>
            </div>

            <div>
                <form:label path="artista">Artista:</form:label>
                <select id="artista" name="artistaId">
                    <c:forEach var="artista" items="${listaArtistas}">
                        <option value="${artista.idArtista}">${artista.nombre} ${artista.apellido}</option>
                    </c:forEach>
                </select>
                <form:errors path="artista"/>
            </div>

            <div>
                <form:label path="album">Álbum:</form:label>
                <form:input path="album" type="text"/>
                <form:errors path="album"/>
            </div>

            <div>
                <form:label path="genero">Género:</form:label>
                <form:input path="genero" type="text"/>
                <form:errors path="genero"/>
            </div>

            <div>
                <form:label path="idioma">Idioma:</form:label>
                <form:input path="idioma" type="text"/>
                <form:errors path="idioma"/>
            </div>

            <button class="guardar-btn" type="submit">Guardar Canción</button>
        </form:form>
        
        <hr>
        <a class="volver-link" href="/canciones">Volver a lista de canciones</a>
    </div>
</body>
</html>