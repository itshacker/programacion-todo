package java3; // Le decimos a Java que esta clase pertenece a la carpeta java3

// Clase que representa una carta individual de la baraja española
// Es la clase más simple: solo guarda el número y el palo de una carta
public class Carta {

    // ─── ATRIBUTOS ───────────────────────────────────────────────────────────

    private int numero;   // El número de la carta (1-7 y 10-12, sin 8 ni 9)
    private String palo;  // El palo: "espadas", "bastos", "oros" o "copas"

    // ─── CONSTRUCTOR ─────────────────────────────────────────────────────────

    // Recibe el número y el palo y los asigna a los atributos
    public Carta(int numero, String palo) {
        this.numero = numero; // this.numero = atributo del objeto, numero = parámetro que nos llega
        this.palo   = palo;   // mismo razonamiento para el palo
    }

    // ─── GETTERS ─────────────────────────────────────────────────────────────

    // Devuelve el número de la carta
    public int getNumero() {
        return numero;
    }

    // Devuelve el palo de la carta
    public String getPalo() {
        return palo;
    }

    // ─── toString ────────────────────────────────────────────────────────────

    // Este método lo hereda toda clase de Object, lo sobreescribimos con @Override
    // Sirve para que cuando hagamos System.out.println(unaCarta) salga texto bonito
    // Sin este método saldría algo como "java3.Carta@1b6d3586" (dirección de memoria)
    @Override
    public String toString() {
        return numero + " de " + palo; // Ej: "7 de espadas", "12 de oros"
    }
}