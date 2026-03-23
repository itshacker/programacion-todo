package java4; // Pertenece a la carpeta java4

import java.util.ArrayList; // Necesitamos ArrayList para recibir los resultados de los métodos

public class Main {

    public static void main(String[] args) {

        // ── Cargamos el inventario desde el archivo JSON ─────────────────────
        // El archivo inventario.json tiene que estar en la misma carpeta desde donde
        // ejecutamos el programa (es decir, en la carpeta java4)
        System.out.println("======================================");
        System.out.println("  SISTEMA DE INVENTARIO - VIDEOJUEGO");
        System.out.println("======================================");

        InventarioJugador inv = new InventarioJugador("java4/inventario.json");

        // ── Mostramos el inventario completo al inicio ───────────────────────
        System.out.println("\n--- INVENTARIO INICIAL ---");
        inv.mostrarInventario();

        // ── Prueba: buscarPorEnergia ─────────────────────────────────────────
        System.out.println("\n--- OBJETOS CON ENERGÍA <= 6 ---");
        ArrayList<ObjetoInventario> baratos = inv.buscarPorEnergia(6);
        if (baratos.isEmpty()) {
            System.out.println("  Ninguno.");
        } else {
            for (int i = 0; i < baratos.size(); i++) {
                System.out.println("  " + baratos.get(i));
            }
        }

        // ── Prueba: consultarUsos por categoría ──────────────────────────────
        System.out.println("\n--- USOS TOTALES DE CATEGORÍA 'recuperacion' ---");
        int usosRecuperacion = inv.consultarUsos(null, "recuperacion", null);
        // Pasamos null en nombre y elemento para que solo filtre por categoría
        System.out.println("  Usos disponibles: " + usosRecuperacion);

        // ── Prueba: consultarUsos por elemento ───────────────────────────────
        System.out.println("\n--- USOS TOTALES DE ELEMENTO 'electricidad' ---");
        int usosElec = inv.consultarUsos(null, null, "electricidad");
        // Pasamos null en nombre y categoría para que solo filtre por elemento
        System.out.println("  Usos disponibles: " + usosElec);

        // ── Prueba: consultarUsos por nombre concreto ────────────────────────
        System.out.println("\n--- USOS DEL OBJETO 'Antídoto' ---");
        int usosAntidoto = inv.consultarUsos("Antídoto", null, null);
        System.out.println("  Usos disponibles: " + usosAntidoto);

        // ── Prueba: usarObjeto con éxito ─────────────────────────────────────
        System.out.println("\n--- USAR 'Poción de energía' (tiene 5 usos) ---");
        boolean resultado1 = inv.usarObjeto("Poción de energía", null);
        System.out.println("  Operación correcta: " + resultado1);
        System.out.println("  Usos restantes de 'Poción de energía': "
                + inv.consultarUsos("Poción de energía", null, null)); // Debe ser 4

        // ── Prueba: usarObjeto hasta eliminarlo ──────────────────────────────
        System.out.println("\n--- USAR 'Antídoto' (tiene 1 uso, debe eliminarse) ---");
        boolean resultado2 = inv.usarObjeto("Antídoto", null);
        System.out.println("  Operación correcta: " + resultado2);
        System.out.println("  Usos restantes de 'Antídoto': "
                + inv.consultarUsos("Antídoto", null, null)); // Debe ser 0 (eliminado)

        // ── Prueba: usarObjeto con objeto inexistente ────────────────────────
        System.out.println("\n--- INTENTAR USAR 'Espada mágica' (no existe) ---");
        boolean resultado3 = inv.usarObjeto("Espada mágica", null);
        System.out.println("  Operación correcta: " + resultado3); // Debe ser false

        // ── Prueba: estrategiaSobrecarga ─────────────────────────────────────
        System.out.println("\n--- ESTRATEGIA DE SOBRECARGA ---");
        System.out.println("  (Categoría con más energía total si se usan todos los objetos)");
        ArrayList<ObjetoInventario> mejores = inv.estrategiaSobrecarga();
        for (int i = 0; i < mejores.size(); i++) {
            System.out.println("  " + mejores.get(i));
        }

        // ── Estado final del inventario ──────────────────────────────────────
        System.out.println("\n--- INVENTARIO FINAL (tras las operaciones) ---");
        inv.mostrarInventario();
    }
}
cd "C:\Users\Usuario\Desktop\nuevo"
javac java4\ObjetoInventario.java java4\InventarioJugador.java java4\Main.java
java java4.Main