package java8;

// ╔══════════════════════════════════════════════════════════════════════╗
// ║                                                                      ║
// ║   EJERCICIO — GESTIÓN DE TIENDA / SUPERMERCADO                      ║
// ║                                                                      ║
// ║  Crea una clase Producto con:                                        ║
// ║   - nombre (String)                                                  ║
// ║   - precio (double)                                                  ║
// ║   - stock (int): unidades disponibles                                ║
// ║                                                                      ║
// ║  Crea una clase Tienda con un ArrayList de productos y:              ║
// ║   - añadirProducto()                                                 ║
// ║   - comprar(nombre, cantidad): comprueba stock y descuenta           ║
// ║   - reponerStock(nombre, cantidad): añade unidades                   ║
// ║   - mostrarCatalogo()                                                ║
// ║   - mostrarAgotados(): productos con stock 0                         ║
// ║   - totalValorTienda(): suma precio*stock de todos los productos     ║
// ║                                                                      ║
// ║  Menú: 1.Ver catálogo  2.Comprar  3.Reponer stock                   ║
// ║        4.Ver agotados  5.Valor total tienda  0.Salir                 ║
// ╚══════════════════════════════════════════════════════════════════════╝

import java.util.ArrayList;
import java.util.Scanner;

// Clase que representa un producto de la tienda
class Producto {

    private String nombre;
    private double precio;
    private int stock; // Unidades disponibles en el almacén

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock  = stock;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int    getStock()  { return stock; }

    // Setter para stock porque lo modificamos al comprar y reponer
    public void setStock(int stock) { this.stock = stock; }

    @Override
    public String toString() {
        return nombre + " - " + String.format("%.2f", precio) + "€ [stock: " + stock + "]";
    }
}

// Clase principal que gestiona la tienda
public class Tienda {

    private ArrayList<Producto> productos;

    public Tienda() {
        productos = new ArrayList<>();

        // Productos de ejemplo con nombre, precio y stock inicial
        productos.add(new Producto("Manzanas",  1.20, 50));
        productos.add(new Producto("Leche",     0.90, 30));
        productos.add(new Producto("Pan",       1.10, 20));
        productos.add(new Producto("Arroz",     0.80, 40));
        productos.add(new Producto("Pasta",     0.70, 35));
        productos.add(new Producto("Aceite",    3.50, 15));
        productos.add(new Producto("Huevos",    2.20, 25));
        productos.add(new Producto("Yogur",     0.60,  0)); // Este empieza agotado (para probar)
    }

    // Busca un producto por nombre (búsqueda parcial, ignora mayúsculas)
    private Producto buscar(String nombre) {
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                return productos.get(i);
            }
        }
        return null; // No encontrado
    }

    // Compra una cantidad de un producto — descuenta del stock
    public void comprar(String nombre, int cantidad) {
        Producto p = buscar(nombre);
        if (p == null) {
            System.out.println("  Producto no encontrado.");
            return;
        }
        if (p.getStock() < cantidad) {
            // No hay suficiente stock para servir ese pedido
            System.out.println("  Stock insuficiente. Solo quedan " + p.getStock() + " unidades.");
            return;
        }
        p.setStock(p.getStock() - cantidad); // Descontamos las unidades compradas
        double total = p.getPrecio() * cantidad; // Calculamos lo que paga el cliente
        System.out.printf("  Compra realizada. Total: %.2f€. Stock restante: %d%n", total, p.getStock());
    }

    // Repone stock de un producto — suma unidades al almacén
    public void reponerStock(String nombre, int cantidad) {
        Producto p = buscar(nombre);
        if (p == null) {
            System.out.println("  Producto no encontrado.");
            return;
        }
        p.setStock(p.getStock() + cantidad); // Sumamos las unidades repuestas
        System.out.println("  Stock actualizado. Nuevo stock de " + p.getNombre() + ": " + p.getStock());
    }

    // Muestra todos los productos del catálogo
    public void mostrarCatalogo() {
        System.out.println("  --- Catálogo ---");
        for (int i = 0; i < productos.size(); i++) {
            System.out.println("  " + (i+1) + ". " + productos.get(i));
        }
    }

    // Muestra solo los productos con stock = 0
    public void mostrarAgotados() {
        System.out.println("  --- Productos agotados ---");
        boolean hayAlguno = false;
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getStock() == 0) {
                System.out.println("  - " + productos.get(i).getNombre());
                hayAlguno = true;
            }
        }
        if (!hayAlguno) System.out.println("  No hay productos agotados.");
    }

    // Calcula el valor total del inventario: suma de (precio * stock) de cada producto
    public void totalValorTienda() {
        double total = 0;
        for (int i = 0; i < productos.size(); i++) {
            // Multiplicamos precio por stock de cada producto y lo sumamos al total
            total += productos.get(i).getPrecio() * productos.get(i).getStock();
        }
        System.out.printf("  Valor total del inventario: %.2f€%n", total);
    }

    // ─── MENÚ ────────────────────────────────────────────────────────────────

    public void menu() {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        do {
            System.out.println("\n================================");
            System.out.println("           TIENDA");
            System.out.println("================================");
            System.out.println("  1. Ver catálogo");
            System.out.println("  2. Comprar producto");
            System.out.println("  3. Reponer stock");
            System.out.println("  4. Ver productos agotados");
            System.out.println("  5. Valor total del inventario");
            System.out.println("  0. Salir");
            System.out.println("================================");
            System.out.print("  Opción: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                mostrarCatalogo();

            } else if (opcion == 2) {
                sc.nextLine();
                System.out.print("  Nombre del producto: ");
                String nombre = sc.nextLine();
                System.out.print("  Cantidad: ");
                int cantidad = sc.nextInt();
                comprar(nombre, cantidad);

            } else if (opcion == 3) {
                sc.nextLine();
                System.out.print("  Nombre del producto a reponer: ");
                String nombre = sc.nextLine();
                System.out.print("  Cantidad a añadir: ");
                int cantidad = sc.nextInt();
                reponerStock(nombre, cantidad);

            } else if (opcion == 4) {
                mostrarAgotados();

            } else if (opcion == 5) {
                totalValorTienda();

            } else if (opcion == 0) {
                System.out.println("  ¡Hasta luego!");

            } else {
                System.out.println("  Opción no válida.");
            }

        } while (opcion != 0);
        sc.close();
    }

    public static void main(String[] args) {
        new Tienda().menu();
    }
}
