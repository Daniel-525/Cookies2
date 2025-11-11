/*
 * Autor: Cristian Arias
 * Fecha y version: 10/11/2025  |  Version: 1.0
 * Descripcion: Clase que implementa la interfaz ProductoServices.
 * Proporciona la logica para listar los productos disponibles en el sistema.
 * En este ejemplo, los datos se generan de forma estatica utilizando Arrays.asList().
 */

// Define el paquete donde se encuentra la clase ProductosServicesImplement.
// "services" agrupa las clases e interfaces que gestionan la logica del negocio.
package services;

// Importa la clase Producto desde el paquete "modelos".
// Permite crear y manipular objetos de tipo Producto.
import modelos.Producto;

// Importa las clases necesarias para manejar listas y arreglos.
// Arrays.asList() se usa para crear una lista a partir de elementos definidos.
import java.util.Arrays;
import java.util.List;

// Declara la clase publica ProductosServicesImplement que implementa la interfaz ProductoServices.
// Esta clase define el comportamiento de los metodos declarados en la interfaz.
public class ProductosServicesImplement implements ProductoServices {

    // Sobrescribe el metodo 'listar' definido en la interfaz ProductoServices.
    // Retorna una lista de productos predefinidos utilizando Arrays.asList().
    @Override
    public List<Producto> listar() {
        // Retorna una lista de objetos Producto con datos de ejemplo.
        return Arrays.asList(
                new Producto(1L, "Laptop", "Computacion", 256.32),
                new Producto(2L, "Mouse", "Computacion", 25.50),
                new Producto(3L, "Cocina", "Cocina", 25.50)
        );
    }
}
