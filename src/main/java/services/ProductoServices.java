/*
 * Autor: Cristian Arias
 * Fecha y version: 10/11/2025  |  Version: 1.0
 * Descripcion: Interfaz que define los metodos del servicio Producto.
 * Establece las operaciones que deben ser implementadas para manejar
 * los datos de los productos, como su listado o futura manipulacion.
 */

// Define el paquete donde se encuentra la interfaz ProductoServices.
// "services" agrupa las clases e interfaces que gestionan la logica del negocio.
package services;

// Importa la clase Producto desde el paquete "modelos".
// Esto permite que la interfaz use el tipo de dato Producto.
import modelos.Producto;

// Importa la clase List de la biblioteca Java.
// List se utiliza para manejar colecciones de objetos de tipo Producto.
import java.util.List;

// Declara la interfaz publica ProductoServices.
// Esta interfaz define los metodos que deben ser implementados por las clases de servicio.
public interface ProductoServices {

    // Metodo que devuelve una lista con todos los productos registrados.
    // Retorna una coleccion de objetos de tipo Producto.
    List<Producto> listar();
}
