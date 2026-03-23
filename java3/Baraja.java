package java3; // Pertenece a la carpeta java3

import java.util.Random; // Necesitamos Random para el método barajar()

// Clase que representa la baraja completa de 40 cartas españolas
// Gestiona qué cartas han salido, cuáles quedan y todas las operaciones
public class Baraja {

    // ─── ATRIBUTOS ───────────────────────────────────────────────────────────

    private Carta[] cartas;  // Array de 40 cartas: es la baraja en sí
    private int indice;      // Puntero que marca la siguiente carta a repartir
                             // Empieza en 0 (primera carta) y sube cada vez que sale una
                             // Cuando llega a 40 significa que no quedan más cartas

    private Carta[] monton;  // Array donde guardamos las cartas que ya han salido
                             // Funciona como un historial de cartas usadas
    private int tamMonton;   // Cuántas cartas hay actualmente en el montón
                             // Usamos este contador porque los arrays no tienen .size()

    // ─── CONSTRUCTOR ─────────────────────────────────────────────────────────

    public Baraja() {
        cartas    = new Carta[40]; // Reservamos espacio para las 40 cartas
        monton    = new Carta[40]; // El montón también puede llegar a tener 40
        indice    = 0;             // Empezamos desde la primera posición
        tamMonton = 0;             // Al principio no ha salido ninguna carta

        // Los 4 palos de la baraja española
        String[] palos = {"espadas", "bastos", "oros", "copas"};

        // Números válidos: la baraja española NO tiene 8 ni 9
        // En vez de un bucle del 1 al 12 con ifs para saltar el 8 y 9,
        // usamos directamente un array con los valores correctos
        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 10, 11, 12};

        int pos = 0; // Esta variable nos dice en qué posición del array cartas[] escribimos

        // Bucle exterior: recorre los 4 palos
        for (int i = 0; i < palos.length; i++) {
            // Bucle interior: para cada palo, recorre los 10 números
            for (int j = 0; j < numeros.length; j++) {
                // Creamos una carta con ese número y ese palo y la metemos en el array
                cartas[pos] = new Carta(numeros[j], palos[i]);
                pos++; // Avanzamos la posición para la siguiente carta
            }
        }
        // Resultado: 4 palos x 10 números = 40 cartas, todas creadas en orden
    }

    // ─── MÉTODOS ─────────────────────────────────────────────────────────────

    // BARAJAR: mezcla aleatoriamente las cartas que aún no han salido
    public void barajar() {
        Random random = new Random(); // Creamos el objeto para generar números aleatorios

        // Algoritmo Fisher-Yates (el más correcto para mezclar arrays):
        // Recorre el array de derecha a izquierda, desde la última posición (39)
        // hasta la posición donde estamos (indice), que es la primera carta disponible
        // En cada paso elige una posición aleatoria entre indice e i, y las intercambia
        for (int i = 39; i > indice; i--) {

            // Generamos un índice aleatorio entre indice (inclusive) e i (inclusive)
            // random.nextInt(i - indice + 1) da un número entre 0 y (i-indice)
            // Sumamos indice para que el rango empiece desde donde están las cartas disponibles
            int j = indice + random.nextInt(i - indice + 1);

            // Intercambiamos cartas[i] con cartas[j] usando una variable temporal
            // (igual que intercambiar dos vasos de agua: necesitas un tercero)
            Carta temp = cartas[i]; // Guardamos cartas[i] antes de pisarlo
            cartas[i] = cartas[j]; // Sobreescribimos cartas[i] con cartas[j]
            cartas[j] = temp;      // Metemos en cartas[j] lo que guardamos antes
        }
        System.out.println("Baraja mezclada correctamente.");
    }

    // SIGUIENTE CARTA: saca la siguiente carta disponible y la manda al montón
    public void siguienteCarta() {
        if (indice >= 40) {
            // indice >= 40 significa que ya hemos repartido todas las cartas
            System.out.println("No hay más cartas en la baraja.");
        } else {
            Carta c = cartas[indice]; // Cogemos la carta en la posición actual del puntero
            monton[tamMonton] = c;    // La añadimos al final del montón
            tamMonton++;              // El montón tiene una carta más
            indice++;                 // Avanzamos el puntero para la próxima vez
            System.out.println("Carta sacada: " + c); // toString() de Carta se llama aquí automáticamente
        }
    }

    // CARTAS DISPONIBLES: dice cuántas cartas quedan sin repartir
    public void cartasDisponibles() {
        // Las cartas disponibles son las que van desde indice hasta el final (39)
        // 40 - indice nos da exactamente ese número
        int disponibles = 40 - indice;
        System.out.println("Cartas disponibles: " + disponibles);
    }

    // DAR CARTAS: reparte n cartas de golpe, si hay suficientes
    public void darCartas(int n) {
        int disponibles = 40 - indice; // Cuántas cartas nos quedan

        if (n > disponibles) {
            // Si piden más cartas de las que hay, no damos ninguna y avisamos
            // El enunciado dice explícitamente "no devolveremos nada" en este caso
            System.out.println("No hay suficientes cartas. Solo quedan " + disponibles + ". No se reparte nada.");
        } else {
            System.out.println("Repartiendo " + n + " cartas:");
            // Bucle que se repite n veces, una por cada carta a repartir
            for (int i = 0; i < n; i++) {
                Carta c = cartas[indice]; // Cogemos la carta en la posición del puntero
                monton[tamMonton] = c;    // La movemos al montón
                tamMonton++;             // El montón crece
                indice++;                // El puntero avanza
                System.out.println("  - " + c); // Mostramos la carta con sangría para que se vea bien
            }
        }
    }

    // CARTAS MONTÓN: muestra las cartas que ya han salido
    public void cartasMonton() {
        if (tamMonton == 0) {
            // Si tamMonton es 0, no ha salido ninguna todavía
            System.out.println("Todavía no ha salido ninguna carta.");
        } else {
            System.out.println("Cartas que ya han salido (" + tamMonton + "):");
            // Recorremos el array monton[] desde 0 hasta tamMonton (no hasta 40,
            // porque el resto del array está vacío / sin inicializar)
            for (int i = 0; i < tamMonton; i++) {
                System.out.println("  - " + monton[i]);
            }
        }
    }

    // MOSTRAR BARAJA: muestra las cartas que QUEDAN en la baraja (no las usadas)
    public void mostrarBaraja() {
        int disponibles = 40 - indice;

        if (disponibles == 0) {
            System.out.println("No quedan cartas en la baraja.");
        } else {
            System.out.println("Cartas restantes en la baraja (" + disponibles + "):");
            // MUY IMPORTANTE: el bucle empieza en indice, no en 0
            // Si empezáramos en 0 mostraríamos también las cartas ya repartidas
            // Al empezar en indice solo mostramos las que aún no han salido
            for (int i = indice; i < 40; i++) {
                System.out.println("  - " + cartas[i]);
            }
        }
    }
}