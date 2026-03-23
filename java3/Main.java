package java3; // Pertenece a la carpeta java3

import java.util.Scanner; // Para leer lo que escribe el usuario por teclado

// Clase ejecutable: contiene el menú y gestiona la interacción con el usuario
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // Scanner que usaremos para leer del teclado
        Baraja baraja = new Baraja();         // Creamos la baraja: esto ya genera las 40 cartas

        int opcion = -1; // Inicializamos opcion a -1 para que el while arranque
                         // Si la inicializáramos a 0 el bucle no entraría nunca

        // El menú sigue mostrándose mientras el usuario no elija 0 (salir)
        while (opcion != 0) {

            // Mostramos el menú completo antes de cada elección
            System.out.println("\n===== MENÚ BARAJA ESPAÑOLA =====");
            System.out.println("1. Barajar las cartas");
            System.out.println("2. Sacar siguiente carta");
            System.out.println("3. Ver cuántas cartas quedan");
            System.out.println("4. Dar un número de cartas");
            System.out.println("5. Ver cartas que ya han salido (montón)");
            System.out.println("6. Ver cartas restantes en la baraja");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt(); // Leemos el número que escribe el usuario

            // Evaluamos qué opción eligió y llamamos al método correspondiente de Baraja
            if (opcion == 1) {
                baraja.barajar(); // Mezcla las cartas restantes

            } else if (opcion == 2) {
                baraja.siguienteCarta(); // Saca una carta

            } else if (opcion == 3) {
                baraja.cartasDisponibles(); // Cuántas quedan

            } else if (opcion == 4) {
                // Para esta opción necesitamos saber cuántas cartas quiere el usuario
                System.out.print("¿Cuántas cartas quieres repartir? ");
                int n = sc.nextInt(); // Leemos el número de cartas pedido
                baraja.darCartas(n);  // Se lo pasamos al método

            } else if (opcion == 5) {
                baraja.cartasMonton(); // Muestra las cartas usadas

            } else if (opcion == 6) {
                baraja.mostrarBaraja(); // Muestra las cartas que quedan

            } else if (opcion == 0) {
                System.out.println("¡Hasta luego!"); // Mensaje de despedida antes de salir

            } else {
                // Cualquier número que no sea del 0 al 6 es inválido
                System.out.println("Opción no válida. Por favor elige un número entre 0 y 6.");
            }

            // Al terminar el if/else el while comprueba de nuevo si opcion != 0
            // Si el usuario eligió 0, el bucle termina y el programa acaba
        }

        sc.close(); // Buena práctica: cerrar el Scanner al terminar el programa
    }
}
cd "c:\Users\Usuario\Desktop\nuevo"
javac java3\Carta.java java3\Baraja.java java3\Main.java
java java3.Main