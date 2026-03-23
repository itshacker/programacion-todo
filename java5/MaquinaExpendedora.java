package java5;

import java.util.ArrayList; // Lista dinámica de productos
import java.util.Scanner;   // Para leer del teclado

public class MaquinaExpendedora {

    // ─── ATRIBUTOS ───────────────────────────────────────────────────────────

    private ArrayList<Producto> productos; // Lista de todos los productos disponibles

    private double totalRecaudado; // Dinero total que ha ingresado la máquina

    // Monedas disponibles dentro de la máquina para dar cambio
    // Las guardamos en arrays paralelos: valor y cantidad
    private double[] valoresMoneda;    // Los 4 tipos de moneda posibles
    private int[]    cantidadMoneda;   // Cuántas monedas hay de cada tipo

    // ─── CONSTRUCTOR ─────────────────────────────────────────────────────────

    public MaquinaExpendedora() {
        productos      = new ArrayList<>();
        totalRecaudado = 0.0;

        // Definimos los 4 tipos de moneda que acepta la máquina
        valoresMoneda  = new double[]{0.10, 0.20, 0.50, 1.00};
        // La máquina arranca con 10 monedas de cada tipo para poder dar cambio
        cantidadMoneda = new int[]{10, 10, 10, 10};

        // ── 8 productos con nombre, precio y stock inicial ────────────────
        productos.add(new Producto("Agua",          0.80, 10));
        productos.add(new Producto("Coca-Cola",     1.50, 8));
        productos.add(new Producto("Coca-Cola Zero",1.50, 8));
        productos.add(new Producto("Naranja",       1.20, 6));
        productos.add(new Producto("Limón",         1.20, 6));
        productos.add(new Producto("Nestea",        1.30, 7));
        productos.add(new Producto("Aquarius",      1.30, 7));
        productos.add(new Producto("Sprite",        1.50, 5));
    }

    // ─── MENÚ PRINCIPAL ──────────────────────────────────────────────────────

    public void menu() {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        do {
            System.out.println("\n================================");
            System.out.println("     MÁQUINA EXPENDEDORA");
            System.out.println("================================");
            System.out.println("  1. Pedir una bebida");
            System.out.println("  2. Ver recaudación total");
            System.out.println("  0. Salir");
            System.out.println("================================");
            System.out.print("  Opción: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                pedirBebida(sc);
            } else if (opcion == 2) {
                System.out.printf("  Total recaudado: %.2f€%n", totalRecaudado);
            } else if (opcion == 0) {
                System.out.println("  ¡Hasta luego!");
            } else {
                System.out.println("  Opción no válida.");
            }

        } while (opcion != 0);

        sc.close();
    }

    // ─── PEDIR BEBIDA ────────────────────────────────────────────────────────

    private void pedirBebida(Scanner sc) {

        // 1. Mostramos la lista de productos disponibles
        System.out.println("\n--- Bebidas disponibles ---");
        for (int i = 0; i < productos.size(); i++) {
            // Solo mostramos los que tienen stock > 0
            if (productos.get(i).getCantidad() > 0) {
                System.out.println("  " + (i + 1) + ". " + productos.get(i));
            }
        }

        // 2. El usuario elige un producto
        System.out.print("Elige una bebida (número): ");
        int idx = sc.nextInt() - 1; // -1 porque el array empieza en 0

        // Comprobamos que el número sea válido
        if (idx < 0 || idx >= productos.size()) {
            System.out.println("  Número no válido.");
            return;
        }

        Producto elegido = productos.get(idx);

        // 3. Comprobamos disponibilidad
        if (elegido.getCantidad() <= 0) {
            System.out.println("  Lo sentimos, ese producto está agotado.");
            return;
        }

        double precio = elegido.getPrecio();
        System.out.printf("  El precio de %s es %.2f€%n", elegido.getNombre(), precio);

        // 4. El usuario introduce dinero hasta cubrir el precio
        double dineroIntroducido = 0.0;

        System.out.println("  Introduce monedas (0.10 / 0.20 / 0.50 / 1.00). Escribe 0 para cancelar.");

        while (dineroIntroducido < precio) {
            System.out.printf("  Llevas %.2f€ de %.2f€. Introduce moneda: ", dineroIntroducido, precio);
            double moneda = sc.nextDouble();

            if (moneda == 0) {
                // El usuario cancela — devolvemos lo que había metido
                System.out.printf("  Operación cancelada. Se devuelven %.2f€%n", dineroIntroducido);
                devolverCambio(dineroIntroducido); // Devolvemos lo que metió
                return;
            }

            // Comprobamos que la moneda sea una de las aceptadas
            if (moneda == 0.10 || moneda == 0.20 || moneda == 0.50 || moneda == 1.00) {
                dineroIntroducido += moneda; // Acumulamos el dinero
                // Añadimos la moneda al stock de la máquina (para poder usarla como cambio)
                for (int i = 0; i < valoresMoneda.length; i++) {
                    if (Math.abs(valoresMoneda[i] - moneda) < 0.001) { // Comparamos doubles con margen
                        cantidadMoneda[i]++;
                        break;
                    }
                }
            } else {
                System.out.println("  Moneda no aceptada. Usa: 0.10, 0.20, 0.50 o 1.00");
            }
        }

        // 5. Descontamos el producto del stock
        elegido.setCantidad(elegido.getCantidad() - 1);

        // 6. Sumamos el precio a la recaudación total
        totalRecaudado += precio;

        System.out.println("\n  ¡Aquí tienes tu " + elegido.getNombre() + "! Que lo disfrutes.");

        // 7. Calculamos y devolvemos el cambio
        // Redondeamos a 2 decimales para evitar errores de coma flotante
        double cambio = Math.round((dineroIntroducido - precio) * 100.0) / 100.0;

        if (cambio > 0) {
            System.out.printf("  Cambio a devolver: %.2f€%n", cambio);
            devolverCambio(cambio);
        } else {
            System.out.println("  Sin cambio.");
        }
    }

    // ─── DEVOLVER CAMBIO ─────────────────────────────────────────────────────

    // Calcula qué monedas usar para devolver la cantidad indicada
    // Empieza por las monedas más grandes (algoritmo voraz / greedy)
    private void devolverCambio(double cambio) {

        // Trabajamos en céntimos para evitar problemas con decimales en doubles
        int cambioEnCentimos = (int) Math.round(cambio * 100);

        System.out.println("  Desglose del cambio:");

        // Recorremos las monedas de mayor a menor (índice 3 = 1€, índice 0 = 0.10€)
        for (int i = valoresMoneda.length - 1; i >= 0; i--) {
            int valorCentimos = (int) Math.round(valoresMoneda[i] * 100); // Ej: 1.00 → 100

            // Cuántas monedas de este tipo necesitamos como máximo
            int necesarias = cambioEnCentimos / valorCentimos;

            // Pero no podemos usar más de las que tiene la máquina
            int aUsar = Math.min(necesarias, cantidadMoneda[i]);

            if (aUsar > 0) {
                System.out.printf("    %d moneda(s) de %.2f€%n", aUsar, valoresMoneda[i]);
                cantidadMoneda[i] -= aUsar;       // Restamos las monedas usadas del stock
                cambioEnCentimos  -= aUsar * valorCentimos; // Reducimos el cambio pendiente
            }
        }

        // Si después de usar todas las monedas aún queda cambio pendiente,
        // es que la máquina no tiene monedas suficientes (caso raro pero posible)
        if (cambioEnCentimos > 0) {
            System.out.printf("  AVISO: No se pudieron devolver %.2f€ (sin monedas suficientes)%n",
                    cambioEnCentimos / 100.0);
        }
    }
}
