// Ejercicio 3.2: Uso de la excepción Unchecked
public class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        if (precio <= 0) {
            // Lanzamos la excepción Runtime. No hace falta poner "throws" en el constructor.
            throw new ProductoInvalidoException("El precio del producto '" + nombre + "' debe ser mayor a cero.");
        }
        
        this.nombre = nombre;
        this.precio = precio;
        System.out.println("Producto " + nombre + " creado correctamente.");
    }
}