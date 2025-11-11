/*
 * Autor: Cristian Arias
 * Fecha y version: 10/11/2025  |  Version: 1.0
 * Descripcion: Clase que representa el modelo de datos "Producto".
 * Contiene los atributos, constructores y metodos necesarios para manejar
 * la informacion de los productos dentro del sistema, tales como su ID, nombre, tipo y precio.
 */

// Define el paquete donde se encuentra la clase Producto.
// "modelos" agrupa las clases que representan entidades o estructuras de datos del sistema.
package modelos;

// Declara la clase publica Producto, que servira como plantilla para crear objetos tipo producto.
public class Producto {

    // Atributo privado que almacena el identificador unico del producto.
    // Se usa tipo Long para admitir valores grandes y evitar limitaciones del tipo int.
    private Long idProducto;

    // Atributo privado que guarda el nombre del producto.
    // Este campo permite identificar o describir el producto (por ejemplo: "Helado de vainilla").
    private String nombre;

    // Atributo privado que define el tipo o categoria del producto.
    // Ejemplo: "Postre", "Bebida", "Comida", etc.
    private String tipo;

    // Atributo privado que almacena el precio del producto.
    // Se utiliza el tipo double para permitir valores decimales (por ejemplo: 2.50).
    private double precio;

    // Constructor vacio: permite crear un objeto Producto sin inicializar sus atributos.
    // Es util cuando los valores se asignan posteriormente, por ejemplo, desde la base de datos.
    public Producto() {}

    // Constructor con parametros: inicializa todos los atributos del producto al momento de crearlo.
    // Recibe los valores de ID, nombre, tipo y precio para establecerlos en el nuevo objeto.
    public Producto(Long idProducto, String nombre, String tipo, double precio) {
        // Asigna el valor recibido al atributo 'idProducto' de la clase.
        this.idProducto = idProducto;
        // Asigna el nombre recibido al atributo 'nombre'.
        this.nombre = nombre;
        // Asigna el tipo recibido al atributo 'tipo'.
        this.tipo = tipo;
        // Asigna el precio recibido al atributo 'precio'.
        this.precio = precio;
    }

    // Metodo getter del atributo 'idProducto'.
    // Devuelve el valor actual del identificador del producto.
    public Long getIdProducto() {
        return idProducto;
    }

    // Metodo setter del atributo 'idProducto'.
    // Permite modificar o establecer el valor del identificador del producto.
    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    // Metodo getter del atributo 'nombre'.
    // Devuelve el nombre actual del producto.
    public String getNombre() {
        return nombre;
    }

    // Metodo setter del atributo 'nombre'.
    // Permite cambiar o asignar un nuevo nombre al producto.
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Metodo getter del atributo 'tipo'.
    // Devuelve el tipo o categoria del producto.
    public String getTipo() {
        return tipo;
    }

    // Metodo setter del atributo 'tipo'.
    // Permite modificar o establecer la categoria del producto.
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    // Metodo getter del atributo 'precio'.
    // Devuelve el valor actual del precio del producto.
    public double getPrecio() {
        return precio;
    }

    // Metodo setter del atributo 'precio'.
    // Permite actualizar o cambiar el valor del precio del producto.
    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
