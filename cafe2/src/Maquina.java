import java.util.ArrayList; // Importamos ArrayList para poder usar listas dinámicas
import java.util.Scanner;   // Importamos Scanner para leer la entrada del usuario por teclado

public class Maquina {

    private String numeroSerie;         // Identificador único de la máquina
    private ArrayList<Cafe> cafes;      // Lista con todos los cafés disponibles en la máquina
    private int vasos;                  // Número de vasos de papel disponibles
    private int gCafe;                  // Gramos de café molido en el depósito
    private int gLeche;                 // Gramos de leche en polvo en el depósito
    private int gCacao;                 // Gramos de cacao en polvo en el depósito
    private int mlAgua;                 // Mililitros de agua en el depósito

    // Constructor: inicializa la máquina con su número de serie y los valores por defecto
    public Maquina(String numeroSerie) {
        this.numeroSerie = numeroSerie; // Guardamos el número de serie que nos pasan
        this.cafes = new ArrayList<>(); // Inicializamos la lista vacía de cafés
        this.vasos = 50;                // La máquina empieza con 50 vasos
        this.gCafe = 1000;              // 1kg de café molido al inicio
        this.gLeche = 1000;             // 1kg de leche en polvo al inicio
        this.gCacao = 1000;             // 1kg de cacao al inicio
        this.mlAgua = 1000;             // 1 litro de agua al inicio

        // Añadimos los cafés predefinidos que ya vienen cargados en la máquina
        cafes.add(new Cafe("Café Solo",        10, 0,  0));  // Solo café, sin leche ni cacao
        cafes.add(new Cafe("Café con Leche",   8,  20, 0));  // Café con bastante leche
        cafes.add(new Cafe("Chocolate",        5,  10, 15)); // Poco café, leche y cacao
        cafes.add(new Cafe("Cappuccino",       10, 15, 5));  // Café, leche espumada y toque de cacao
        cafes.add(new Cafe("Cortado",          10, 5,  0));  // Café solo con un chorrito de leche
    }

    // Muestra el menú principal en bucle hasta que el usuario decida salir
    public void menu() {
        Scanner sc = new Scanner(System.in); // Creamos el Scanner para leer del teclado
        int opcion; // Variable donde guardaremos la opción elegida por el usuario

        do {
            // Mostramos el menú con el número de serie de la máquina
            System.out.println("\n=============================");
            System.out.println("  MÁQUINA DE CAFÉ " + numeroSerie);
            System.out.println("=============================");
            System.out.println("  1. Pedir un café");
            System.out.println("  2. Rellenar depósito");
            System.out.println("  3. Añadir nuevo café");
            System.out.println("  0. Salir");
            System.out.println("=============================");
            System.out.print("  Selecciona una opción: ");
            opcion = sc.nextInt(); // Leemos la opción del usuario

            // Según la opción elegida, llamamos al método correspondiente
            switch (opcion) {
                case 1: pedirCafe(sc); break;   // El usuario quiere un café
                case 2: rellenar(sc); break;    // El técnico quiere rellenar algo
                case 3: nuevoCafe(sc); break;   // Se quiere añadir una nueva bebida
                case 0: System.out.println("\n¡Hasta luego! "); break; // Salimos del programa
                default: System.out.println(" Opción no válida, inténtalo de nuevo."); // Opción fuera de rango
            }

        } while (opcion != 0); // El bucle continúa mientras el usuario no escriba 0

        sc.close(); // Cerramos el Scanner al terminar para liberar recursos
    }

    // Método que gestiona el proceso de pedir y preparar un café
    private void pedirCafe(Scanner sc) {

        // Comprobamos que haya al menos un tipo de café disponible en la lista
        if (cafes.isEmpty()) {
            System.out.println("  No hay ningún café disponible en la máquina.");
            return; // Salimos del método si no hay cafés
        }

        // Mostramos la lista de cafés numerada para que el usuario elija
        System.out.println("\n--- Cafés disponibles ---");
        for (int i = 0; i < cafes.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + cafes.get(i)); // Imprimimos cada café con su número
        }

        System.out.print("Elige un café (1-" + cafes.size() + "): ");
        int idx = sc.nextInt() - 1; // Restamos 1 porque los arrays empiezan en 0

        // Comprobamos que el número introducido esté dentro del rango válido
        if (idx < 0 || idx >= cafes.size()) {
            System.out.println(" Número de café no válido.");
            return; // Salimos si la elección no es válida
        }

        Cafe elegido = cafes.get(idx); // Obtenemos el café elegido de la lista

        // El agua necesaria es la suma de todos los ingredientes del café
        int aguaNecesaria = elegido.gCafe + elegido.gLeche + elegido.gCacao;

        // Comprobamos si hay suficientes ingredientes para preparar el café
        if (gCafe < elegido.gCafe) {
            System.out.println("  No queda suficiente café molido."); return;
        }
        if (gLeche < elegido.gLeche) {
            System.out.println("  No queda suficiente leche en polvo."); return;
        }
        if (gCacao < elegido.gCacao) {
            System.out.println("  No queda suficiente cacao."); return;
        }
        if (mlAgua < aguaNecesaria) {
            System.out.println("  No queda suficiente agua."); return;
        }
        if (vasos < 1) {
            System.out.println("  No quedan vasos disponibles."); return;
        }

        // Si llegamos aquí, hay ingredientes suficientes: descontamos todo
        gCafe  -= elegido.gCafe;   // Restamos los gramos de café usados
        gLeche -= elegido.gLeche;  // Restamos los gramos de leche usados
        gCacao -= elegido.gCacao;  // Restamos los gramos de cacao usados
        mlAgua -= aguaNecesaria;   // Restamos el agua usada
        vasos--;                   // Usamos un vaso

        System.out.println("\n ¡" + elegido.nombre + " listo! Que lo disfrutes.");
        // Mostramos el estado actual de los depósitos tras preparar el café
        System.out.println("   [Café: " + gCafe + "g | Leche: " + gLeche + "g | Cacao: " + gCacao + "g | Agua: " + mlAgua + "ml | Vasos: " + vasos + "]");
    }

    // Método para rellenar cualquiera de los depósitos de la máquina
    private void rellenar(Scanner sc) {
        System.out.println("\n--- Rellenar depósito ---");
        System.out.println("  1. Café   2. Leche   3. Cacao   4. Agua   5. Vasos");
        System.out.print("¿Qué depósito quieres rellenar? ");
        int tipo = sc.nextInt(); // Leemos qué depósito se quiere rellenar

        System.out.print("¿Cuántos gramos/mililitros añades? ");
        int cantidad = sc.nextInt(); // Leemos la cantidad a añadir

        // Validamos que la cantidad sea positiva y no supere el máximo permitido
        if (cantidad <= 0) {
            System.out.println(" La cantidad debe ser mayor que 0.");
            return;
        }
        if (cantidad > 1000) {
            System.out.println(" No se puede añadir más de 1000g/ml de una vez."); // Límite de capacidad
            return;
        }

        // Sumamos la cantidad al depósito correspondiente
        switch (tipo) {
            case 1: gCafe  += cantidad; System.out.println(" Café rellenado. Total: "  + gCafe  + "g");  break;
            case 2: gLeche += cantidad; System.out.println(" Leche rellenada. Total: " + gLeche + "g");  break;
            case 3: gCacao += cantidad; System.out.println(" Cacao rellenado. Total: " + gCacao + "g");  break;
            case 4: mlAgua += cantidad; System.out.println(" Agua rellenada. Total: "  + mlAgua + "ml"); break;
            case 5: vasos  += cantidad; System.out.println(" Vasos añadidos. Total: "  + vasos  + " vasos"); break;
            default: System.out.println(" Opción no válida."); // Número fuera del menú
        }
    }

    // Método para añadir un nuevo tipo de café a la lista de la máquina
    private void nuevoCafe(Scanner sc) {
        sc.nextLine(); // Limpiamos el salto de línea que quedó pendiente del nextInt() anterior

        System.out.println("\n--- Añadir nuevo café ---");

        System.out.print("Nombre del café: ");
        String nombre = sc.nextLine(); // Leemos el nombre completo (puede tener espacios)

        System.out.print("Gramos de café molido: ");
        int gc = sc.nextInt(); // Leemos los gramos de café que necesita

        System.out.print("Gramos de leche en polvo: ");
        int gl = sc.nextInt(); // Leemos los gramos de leche que necesita

        System.out.print("Gramos de cacao: ");
        int gca = sc.nextInt(); // Leemos los gramos de cacao que necesita

        cafes.add(new Cafe(nombre, gc, gl, gca)); // Creamos el nuevo café y lo añadimos a la lista
        System.out.println("perfecto '" + nombre + "' añadido correctamente al menú.");
    }
}
