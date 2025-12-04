<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>  
<%@ page isErrorPage="true" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Editar Canción</title>
        <link rel="stylesheet" href="/css/styles.css">
    </head>
    <body>
        <h2>Editar Canción - ${cancion.titulo}</h2>
        
        <form:form action="/canciones/procesa/editar/${cancion.id}" method="POST" modelAttribute="cancion">
    
            <input type="hidden" name="_method" value="PUT"/>
            
            <div>
                <form:label path="titulo">Título:</form:label>
                <form:input path="titulo" type="text"/>
                <form:errors path="titulo"/>
            </div>
            
            <div>
                <form:label path="artista">Artista:</form:label>
                <select id="artista" name="artistaId">
                    <c:forEach var="artista" items="${listaArtistas}">
                    <option value="${artista.idArtista}" 
                        ${artista.idArtista == cancion.artista.idArtista ? 'selected' : ''}>
                        ${artista.nombre} ${artista.apellido}
                    </option>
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
            
            <button class="guardar-btn" type="submit">Guardar Cambios</button>
        </form:form>
        <a class="volver-link" href="/canciones">Volver a lista de canciones</a>
    </body>
</html>