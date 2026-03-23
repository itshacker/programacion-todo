package java5; // Carpeta java5

// Clase que representa un producto de la máquina expendedora
public class Producto {

    // ─── ATRIBUTOS ───────────────────────────────────────────────────────────

    private String nombre;    // Nombre del producto, ej: "Coca-Cola"
    private double precio;    // Precio en euros, ej: 1.50
    private int cantidad;     // Unidades disponibles en la máquina

    // ─── CONSTRUCTOR ─────────────────────────────────────────────────────────

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre   = nombre;
        this.precio   = precio;
        this.cantidad = cantidad;
    }

    // ─── GETTERS Y SETTER ────────────────────────────────────────────────────

    public String getNombre()   { return nombre; }
    public double getPrecio()   { return precio; }
    public int    getCantidad() { return cantidad; }

    // Solo necesitamos modificar la cantidad (cuando se vende un producto)
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    // ─── toString ────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        // Usamos String.format para mostrar el precio siempre con 2 decimales
        return nombre + " - " + String.format("%.2f", precio) + "€  [stock: " + cantidad + "]";
    }
}
