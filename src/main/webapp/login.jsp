<%--
 * Autor: Cristian Arias
 * Fecha y version: 10/11/2025  |  Version: 1.0
 * Descripcion: Pagina JSP que muestra el formulario de inicio de sesion.
 * Permite al usuario ingresar sus credenciales (usuario y contrasena)
 * para acceder al sistema. Usa la hoja de estilos "estilos.css" para
 * mantener un diseno uniforme con el resto del sitio.
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %> <!-- Configura la codificacion de la pagina y el lenguaje -->

<html> <!-- Inicio del documento HTML -->
<head>
    <title>Inicio de Sesion</title> <!-- Titulo que aparece en la pestana del navegador -->
    <!-- Enlace a la hoja de estilos CSS externa ubicada en la carpeta 'css' -->
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/estilos.css">
</head>

<body> <!-- Cuerpo principal de la pagina -->

<!-- Contenedor general que agrupa todo el contenido central -->
<div class="contenedor">

    <!-- Titulo principal del formulario -->
    <h1>Inicio de Sesion</h1>

    <!-- Formulario que envia los datos al servlet 'LoginServlet' mediante metodo POST -->
    <form action="/manejoDeCookies/login" method="post">

        <!-- Campo para ingresar el nombre de usuario -->
        <div>
            <label for="usuario">Ingrese el Usuario</label> <!-- Etiqueta asociada al campo de texto -->
            <input type="text" id="usuario" name="user" placeholder="Usuario12"> <!-- Campo de entrada de texto -->
        </div>

        <!-- Campo para ingresar la contrasena -->
        <div>
            <label for="password">Ingrese la Contrasena</label> <!-- Etiqueta para el campo de contrasena -->
            <input type="password" id="password" name="password" placeholder="***********"> <!-- Campo de tipo contrasena -->
        </div>

        <!-- Boton para enviar el formulario -->
        <div>
            <input type="submit" value="Entrar"> <!-- Boton de envio -->
        </div>
    </form>

    <!-- Enlace para regresar a la pagina principal -->
    <div style="text-align:center; margin-top:15px;"> <!-- Seccion centrada con margen superior -->
        <a href="<%= request.getContextPath() %>/index.html" class="boton">Regresar al inicio</a>
    </div>

</div> <!-- Fin del contenedor principal -->

</body> <!-- Fin del cuerpo -->
</html> <!-- Fin del documento HTML -->
