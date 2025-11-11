/*
 * Autor: Cristian Arias
 * Fecha y version: 10/11/2025  |  Version: 1.0
 * Descripcion: Servlet que gestiona el inicio de sesion de usuarios.
 * Valida las credenciales, crea una cookie de autenticacion y redirige
 * al usuario dependiendo del resultado del login.
 */

// Define el paquete donde se encuentra el servlet LoginServlet.
// "servlet" agrupa las clases que gestionan las peticiones HTTP del sistema.
package servlet;

// Importa las clases necesarias para trabajar con servlets y peticiones HTTP.
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Optional;

// Define las rutas en las que este servlet respondera.
// En este caso: "/login" y "/login.html".
@WebServlet({"/login", "/login.html"})
public class LoginServlet extends HttpServlet {

    // Inicializamos las variables estaticas que almacenan las credenciales del login.
    final static String USERNAME = "admin";
    final static String PASSWORD = "12345";

    // Metodo doGet: maneja las solicitudes HTTP de tipo GET.
    // Se utiliza para mostrar el formulario o la sesion iniciada.
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Obtiene las cookies enviadas en la peticion.
        // Si no existen, crea un arreglo vacio para evitar errores nulos.
        Cookie[] cookies = req.getCookies() != null ? req.getCookies() : new Cookie[0];

        // Busca dentro de las cookies si existe una llamada "username".
        // Si se encuentra, su valor se convierte en tipo String.
        Optional<String> cookieOptional = Arrays.stream(cookies)
                .filter(c -> "username".equals(c.getName()))
                .map(Cookie::getValue)
                .findAny();

        // Verifica si la cookie "username" esta presente (usuario ya logueado).
        if (cookieOptional.isPresent()) {
            // Define el tipo de contenido de la respuesta en HTML.
            resp.setContentType("text/html;charset=UTF-8");

            // Usa PrintWriter para escribir contenido HTML en la respuesta.
            try (PrintWriter out = resp.getWriter()) {
                // Estructura HTML generada dinamicamente.
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<meta charset=\"UTF-8\">");
                out.println("<title>Login " + cookieOptional.get() + "</title>");
                out.println("</head>");
                out.println("<body>");
                out.println("Bienvenido a mi sistema " + cookieOptional.get() + " has iniciado sesion correctamente.");
                out.println("<h1>Login</h1>");
                out.println("<a href='" + req.getContextPath() + "/index.html'>Regresar al inicio</a>");
                out.println("</body>");
                out.println("</html>");
            }

        } else {
            // Si no hay cookie, se redirige al formulario JSP de login.
            getServletContext().getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }

    // Metodo doPost: maneja las solicitudes HTTP de tipo POST.
    // Se ejecuta cuando el usuario envia el formulario de login.
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Obtiene los valores ingresados por el usuario en el formulario.
        String username = req.getParameter("user");
        String password = req.getParameter("password");

        // Verifica si las credenciales coinciden con las predefinidas.
        if (username.equals(USERNAME) && password.equals(PASSWORD)) {
            // Define el tipo de contenido de la respuesta en HTML.
            resp.setContentType("text/html;charset=UTF-8");

            // Crea una cookie con el nombre de usuario para mantener la sesion.
            Cookie cookie = new Cookie("username", username);
            resp.addCookie(cookie);

            // Genera la pagina HTML de confirmacion de login.
            try (PrintWriter out = resp.getWriter()) {
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<meta charset=\"UTF-8\">");
                out.println("<title>Login Correcto</title>");
                out.println("</head>");
                out.println("<body>");
                out.println("<h1>Bienvenido a mi aplicacion " + username + " Sesion con Exito!</h1>");
                out.println("<a href='" + req.getContextPath() + "/index.html'>Volver al inicio</a>");
                out.println("</body>");
                out.println("</html>");
            }

            // Redirige al usuario a la pagina principal despues del login.
            resp.sendRedirect(req.getContextPath() + "/index.html");
        } else {
            // Si las credenciales son incorrectas, envia un error de autenticacion.
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Lo sentimos, no tiene acceso o revise las credenciales");
        }
    }
}
