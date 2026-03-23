package java2;
import java.util.Scanner; // Importamos Scanner para leer datos por teclado

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // Creamos el Scanner que usaremos en todo el programa

        // ── 1. Pedimos el tamaño del array ──────────────────────────────────
        System.out.print("¿Cuántas contraseñas quieres generar? ");
        int tamanho = sc.nextInt(); // Guardamos el número que introduce el usuario

        // ── 2. Pedimos la longitud de las contraseñas ────────────────────────
        System.out.print("¿Qué longitud tendrán las contraseñas? ");
        int longitud = sc.nextInt(); // Guardamos la longitud antes del bucle, como pide el enunciado

        // ── 3. Creamos los dos arrays ────────────────────────────────────────
        Contrasenha[] passwords = new Contrasenha[tamanho]; // Array de objetos Contrasenha
        boolean[] esFuerte = new boolean[tamanho];           // Array paralelo de booleanos

        // ── 4. Bucle que crea los objetos y evalúa si son fuertes ────────────
        for (int i = 0; i < tamanho; i++) {         // Recorremos cada posición del array
            passwords[i] = new Contrasenha(longitud); // Creamos el objeto con la longitud pedida
            esFuerte[i] = passwords[i].esFuerte();    // Evaluamos si es fuerte y guardamos el booleano
        }

        // ── 5. Mostramos los resultados en el formato pedido ─────────────────
        System.out.println(); // Línea en blanco para separar visualmente
        for (int i = 0; i < tamanho; i++) {                      // Otro bucle para imprimir
            System.out.println(passwords[i].getContrasena() + " " + esFuerte[i]);
            // Imprime: <contraseña> <true/false>
        }

        sc.close(); // Cerramos el Scanner al terminar el programa
    }
}

cd ..
javac java2\Contrasenha.java java2\Main.java
java java2.Main