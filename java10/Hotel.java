package java10;

// ╔══════════════════════════════════════════════════════════════════════╗
// ║                                                                      ║
// ║   EJERCICIO — GESTIÓN DE HOTEL                                      ║
// ║                                                                      ║
// ║  Crea una clase Habitacion con:                                      ║
// ║   - numero (int): número de habitación                               ║
// ║   - tipo (String): "simple", "doble" o "suite"                       ║
// ║   - precioPorNoche (double)                                          ║
// ║   - ocupada (boolean): si está reservada o no                        ║
// ║   - cliente (String): nombre del cliente (null si libre)             ║
// ║                                                                      ║
// ║  Métodos:                                                            ║
// ║   - reservar(cliente): ocupa la habitación si está libre             ║
// ║   - liberar(): deja la habitación libre y calcula precio por noches  ║
// ║                                                                      ║
// ║  Crea una clase Hotel con ArrayList de habitaciones y métodos:       ║
// ║   - mostrarTodas()                                                   ║
// ║   - mostrarLibres()                                                  ║
// ║   - buscarPorNumero(numero)                                          ║
// ║   - reservar(numero, cliente, noches)                                ║
// ║   - liberar(numero)                                                  ║
// ║                                                                      ║
// ║  Menú: 1.Ver todas  2.Ver libres  3.Reservar  4.Liberar  0.Salir    ║
// ╚══════════════════════════════════════════════════════════════════════╝

import java.util.ArrayList;
import java.util.Scanner;

// Clase que representa una habitación del hotel
class Habitacion {

    private int    numero;         // Número de la habitación, ej: 101
    private String tipo;           // Tipo: "simple", "doble" o "suite"
    private double precioPorNoche; // Lo que cuesta por noche
    private boolean ocupada;       // true si hay cliente dentro
    private String cliente;        // Nombre del cliente (null si está libre)
    private int noches;            // Noches que lleva reservada

    public Habitacion(int numero, String tipo, double precioPorNoche) {
        this.numero         = numero;
        this.tipo           = tipo;
        this.precioPorNoche = precioPorNoche;
        this.ocupada        = false;  // Al crearse, la habitación está libre
        this.cliente        = null;
        this.noches         = 0;
    }

    public int     getNumero()         { return numero; }
    public String  getTipo()           { return tipo; }
    public double  getPrecioPorNoche() { return precioPorNoche; }
    public boolean isOcupada()         { return ocupada; }
    public String  getCliente()        { return cliente; }

    // Reserva la habitación para un cliente
    public boolean reservar(String nombreCliente, int noches) {
        if (ocupada) {
            System.out.println("  La habitación " + numero + " ya está ocupada por " + cliente);
            return false;
        }
        this.ocupada  = true;
        this.cliente  = nombreCliente;
        this.noches   = noches;
        System.out.println("  Habitación " + numero + " reservada para " + nombreCliente
                + " (" + noches + " noches).");
        return true;
    }

    // Libera la habitación y calcula la factura
    public boolean liberar() {
        if (!ocupada) {
            System.out.println("  La habitación " + numero + " ya estaba libre.");
            return false;
        }
        double total = precioPorNoche * noches; // Total a cobrar
        System.out.printf("  Habitación %d liberada. Cliente: %s | %d noches x %.2f€ = %.2f€%n",
                numero, cliente, noches, precioPorNoche, total);
        // Reseteamos todo
        this.ocupada = false;
        this.cliente = null;
        this.noches  = 0;
        return true;
    }

    @Override
    public String toString() {
        String estado = ocupada ? "OCUPADA por " + cliente : "LIBRE";
        return "Hab." + numero + " [" + tipo + "] - " + String.format("%.2f", precioPorNoche)
             + "€/noche → " + estado;
    }
}

// Clase principal que gestiona el hotel
public class Hotel {

    private ArrayList<Habitacion> habitaciones;
    private String nombre;

    public Hotel(String nombre) {
        this.nombre       = nombre;
        this.habitaciones = new ArrayList<>();

        // Creamos 8 habitaciones de ejemplo: simples, dobles y suites
        habitaciones.add(new Habitacion(101, "simple", 50.0));
        habitaciones.add(new Habitacion(102, "simple", 50.0));
        habitaciones.add(new Habitacion(103, "doble",  80.0));
        habitaciones.add(new Habitacion(104, "doble",  80.0));
        habitaciones.add(new Habitacion(105, "doble",  80.0));
        habitaciones.add(new Habitacion(201, "suite", 150.0));
        habitaciones.add(new Habitacion(202, "suite", 150.0));
        habitaciones.add(new Habitacion(203, "suite", 180.0));
    }

    // Busca una habitación por su número
    private Habitacion buscarPorNumero(int numero) {
        for (int i = 0; i < habitaciones.size(); i++) {
            if (habitaciones.get(i).getNumero() == numero) {
                return habitaciones.get(i);
            }
        }
        return null; // No existe esa habitación
    }

    // Muestra todas las habitaciones con su estado
    public void mostrarTodas() {
        System.out.println("  --- Todas las habitaciones ---");
        for (int i = 0; i < habitaciones.size(); i++) {
            System.out.println("  " + habitaciones.get(i));
        }
    }

    // Muestra solo las habitaciones libres
    public void mostrarLibres() {
        System.out.println("  --- Habitaciones libres ---");
        boolean hayAlguna = false;
        for (int i = 0; i < habitaciones.size(); i++) {
            if (!habitaciones.get(i).isOcupada()) {
                System.out.println("  " + habitaciones.get(i));
                hayAlguna = true;
            }
        }
        if (!hayAlguna) System.out.println("  El hotel está completo.");
    }

    // ─── MENÚ ────────────────────────────────────────────────────────────────

    public void menu() {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        do {
            System.out.println("\n================================");
            System.out.println("     HOTEL " + nombre.toUpperCase());
            System.out.println("================================");
            System.out.println("  1. Ver todas las habitaciones");
            System.out.println("  2. Ver habitaciones libres");
            System.out.println("  3. Reservar habitación");
            System.out.println("  4. Liberar habitación (checkout)");
            System.out.println("  0. Salir");
            System.out.println("================================");
            System.out.print("  Opción: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                mostrarTodas();

            } else if (opcion == 2) {
                mostrarLibres();

            } else if (opcion == 3) {
                sc.nextLine();
                System.out.print("  Número de habitación: ");
                int num = sc.nextInt();
                sc.nextLine();
                System.out.print("  Nombre del cliente: ");
                String cliente = sc.nextLine();
                System.out.print("  Número de noches: ");
                int noches = sc.nextInt();
                Habitacion h = buscarPorNumero(num);
                if (h != null) h.reservar(cliente, noches);
                else           System.out.println("  Habitación no encontrada.");

            } else if (opcion == 4) {
                System.out.print("  Número de habitación a liberar: ");
                int num = sc.nextInt();
                Habitacion h = buscarPorNumero(num);
                if (h != null) h.liberar();
                else           System.out.println("  Habitación no encontrada.");

            } else if (opcion == 0) {
                System.out.println("  ¡Hasta luego!");

            } else {
                System.out.println("  Opción no válida.");
            }

        } while (opcion != 0);
        sc.close();
    }

    public static void main(String[] args) {
        new Hotel("Java Palace").menu();
    }
}
