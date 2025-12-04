<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>  
<%@ page isErrorPage="true" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Detalle canción</title>
<link rel="stylesheet" href="/css/styles.css">
</head>
<body>
	<h1>${cancion.titulo}</h1>
    <ul class=detalle-lista>
        <li>Artista: ${cancion.artista.nombre} ${cancion.artista.apellido}</li>
	    <li>Álbum: ${cancion.album}</li>
	    <li>Genero: ${cancion.genero}</li>
	    <li>Idioma: ${cancion.idioma}</li>
    </ul>
    <form action="/canciones/eliminar/${cancion.id}" method="POST">
        <input type="hidden" name="_method" value="DELETE"/>
        <input class="guardar-btn" type="submit" value="Eliminar Canción"/>
    </form>
    <a class="volver-link" href="/canciones/formulario/editar/${cancion.id}">Actualizar Canción</a>
    
	<a class="volver-link" href="/canciones">Volver a la lista de canciones</a>
</body>
</html>