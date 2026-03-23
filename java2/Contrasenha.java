package java2;

import java.util.Random;   // Importamos Random para generar caracteres al azar
import java.util.Scanner;  // Importamos Scanner para leer por teclado

// Declaramos la clase Contrasenha
public class Contrasenha {

    // ─── ATRIBUTOS ───────────────────────────────────────────────────────────

    private int longitud;       // Guarda la longitud que tendrá la contraseña
    private String contrasena;  // Guarda el texto de la contraseña generada

    // Todos los caracteres posibles que puede tener la contraseña
    // Letras mayúsculas + minúsculas + dígitos + los 4 especiales pedidos
    private static final String CARACTERES =
        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789/_$-";

    // ─── CONSTRUCTORES ───────────────────────────────────────────────────────

    // Constructor por defecto: longitud fija de 8
    public Contrasenha() {
        this.longitud = 8;           // Asignamos longitud 8
        generarContrasena();         // Llamamos al método que construye la contraseña
    }

    // Constructor con longitud personalizada
    public Contrasenha(int longitud) {
        this.longitud = longitud;    // Guardamos la longitud que nos pasan
        generarContrasena();         // Generamos la contraseña con esa longitud
    }

    // ─── MÉTODOS ─────────────────────────────────────────────────────────────

    // Genera la contraseña aleatoria con la longitud del objeto
    public void generarContrasena() {
        Random random = new Random();          // Creamos el generador de números aleatorios
        StringBuilder sb = new StringBuilder(); // StringBuilder es más eficiente que juntar Strings con +

        for (int i = 0; i < this.longitud; i++) {             // Repetimos tantas veces como longitud tenga
            int indice = random.nextInt(CARACTERES.length());  // Número aleatorio entre 0 y el tamaño del pool
            sb.append(CARACTERES.charAt(indice));              // Añadimos el carácter en esa posición
        }

        this.contrasena = sb.toString(); // Convertimos el StringBuilder a String y lo guardamos
    }

    // Devuelve true si la contraseña cumple todos los criterios de fortaleza
    public boolean esFuerte() {
        int mayusculas = 0;   // Contador de letras mayúsculas
        int minusculas = 0;   // Contador de letras minúsculas
        int numeros = 0;      // Contador de dígitos
        int especiales = 0;   // Contador de caracteres especiales (/, _, $, -)

        for (int i = 0; i < this.contrasena.length(); i++) { // Recorremos cada carácter
            char c = this.contrasena.charAt(i);               // Sacamos el carácter en la posición i

            if (Character.isUpperCase(c)) {   // Si es letra mayúscula
                mayusculas++;
            } else if (Character.isLowerCase(c)) { // Si es letra minúscula
                minusculas++;
            } else if (Character.isDigit(c)) { // Si es un dígito
                numeros++;
            } else if (c == '/' || c == '_' || c == '$' || c == '-') { // Si es uno de los 4 especiales
                especiales++;
            }
        }

        // Condiciones del enunciado: >2 mayus, >2 minus, >5 números, >=2 especiales
        return mayusculas > 2 && minusculas > 2 && numeros > 5 && especiales >= 2;
    }

    // Pide por teclado una nueva contraseña y la asigna al objeto
    public void modificarContrasena() {
        Scanner sc = new Scanner(System.in);             // Creamos el Scanner para leer del teclado
        System.out.print("Introduce la nueva contraseña: "); // Pedimos al usuario que escriba
        this.contrasena = sc.nextLine();                 // Leemos la línea completa y la guardamos
        this.longitud = this.contrasena.length();        // Actualizamos la longitud según la nueva contraseña
        // Nota: no cerramos sc aquí para no cerrar System.in si hay más lectura en el programa
    }

    // ─── GETTERS Y SETTER ────────────────────────────────────────────────────

    // Devuelve el texto de la contraseña
    public String getContrasena() {
        return this.contrasena;
    }

    // Devuelve la longitud actual
    public int getLongitud() {
        return this.longitud;
    }

    // Cambia la longitud (no regenera automáticamente, eso lo hace generarContrasena)
    public void setLongitud(int longitud) {
        this.longitud = longitud;
    }
}