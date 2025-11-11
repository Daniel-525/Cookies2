package servlet;
/*
 * Autor: Cristian Arias
 * Fecha y version: 10/11/2025 | Version: 1.0
 * Descripcion: Servlet que genera una pagina HTML con el listado de productos.
 * Si el usuario tiene una sesion activa (cookie "username"), se muestra tambien el precio.
 */

// Importa las clases necesarias para trabajar con servlets y peticiones HTTP.
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Importa las clases del modelo y del servicio de productos.
import modelos.Producto;
import services.ProductoServices;
import services.ProductosServicesImplement;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

// Define la ruta URL donde este servlet respondera.
@WebServlet("/producto.xls")
public class ProductoXlsServlet extends HttpServlet {

    // Metodo doGet: se ejecuta cuando el navegador realiza una peticion HTTP GET.
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // Crea una instancia del servicio de productos.
        ProductoServices service = new ProductosServicesImplement();

        // Llama al metodo listar() del servicio para obtener la lista de productos.
        List<Producto> productos = service.listar();

        // Obtiene las cookies de la peticion. Si no existen, crea un arreglo vacio.
        Cookie[] cookies = req.getCookies() != null ? req.getCookies() : new Cookie[0];

        // Busca dentro de las cookies si existe una llamada "username".
        // Si se encuentra, guarda su valor (nombre del usuario).
        Optional<String> cookieOptional = Arrays.stream(cookies)
                .filter(c -> "username".equals(c.getName()))
                .map(Cookie::getValue)
                .findAny();

        // Define el tipo de contenido de la respuesta como HTML con codificacion UTF-8.
        resp.setContentType("text/html;charset=UTF-8");

        // Crea un objeto PrintWriter para escribir la salida HTML en la respuesta.
        try (PrintWriter out = resp.getWriter()) {

            // Estructura basica del documento HTML.
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset=\"utf-8\">");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Listado de productos</h1>");

            // Crea una tabla HTML para mostrar los datos.
            out.println("<table>");
            out.println("<tr>");
            out.println("<th>ID PRODUCTO</th>");
            out.println("<th>NOMBRE</th>");
            out.println("<th>TIPO</th>");

            // Si el usuario tiene una cookie de sesion, tambien se mostrara el precio.
            if (cookieOptional.isPresent()) {
                out.println("<th>PRECIO</th>");
            }
            out.println("</tr>");

            // Recorre la lista de productos y los muestra en filas dentro de la tabla.
            productos.forEach(p -> {
                out.println("<tr>");
                out.println("<td>" + p.getIdProducto() + "</td>");
                out.println("<td>" + p.getNombre() + "</td>");
                out.println("<td>" + p.getTipo() + "</td>");
                // Si el usuario tiene la cookie, muestra la columna del precio.
                if (cookieOptional.isPresent()) {
                    out.println("<td>" + p.getPrecio() + "</td>");
                }
                out.println("</tr>");
            });

            // Cierra la tabla HTML.
            out.println("</table>");

            // Agrega un enlace para regresar a la pagina principal.
            out.println("<a href='" + req.getContextPath() + "/index.html'>Regresar al inicio</a>");

            // Cierra las etiquetas HTML.
            out.println("</body>");
            out.println("</html>");
        }
    }
}
