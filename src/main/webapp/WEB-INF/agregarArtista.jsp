<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Agregar Nuevo Artista</title>
    <link rel="stylesheet" href="/css/styles.css">
</head>
<body>
    <div>
        <h1>Agregar Nuevo Artista</h1>
        
        <form:form method="POST" action="/artistas/procesa/agregar" modelAttribute="artista">
            <div>
                <div>
                    <div>
                        <form:label path="nombre">Nombre:</form:label>
                        <form:input path="nombre" />
                    </div>
                    
                    <div>
                        <form:label path="apellido">Apellido:</form:label>
                        <form:input path="apellido" />
                    </div>
                </div>
            </div>
            
            <div>
                <form:label path="biografia">Biografía:</form:label>
                <form:textarea path="biografia" rows="5" />
            </div>
            
            <div>
                <button class="guardar-btn" type="submit">Guardar Artista</button>
                <br>
                <a href="/artistas" class="volver-link">Volver a lista de artistas</a>
            </div>
        </form:form>
    </div>
</body>
</html>