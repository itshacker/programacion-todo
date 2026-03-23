public class Cafe {

    public String nombre;       // Nombre del café, ej: "Cappuccino"
    public int gCafe;           // Gramos de café molido necesarios
    public int gLeche;          // Gramos de leche en polvo necesarios
    public int gCacao;          // Gramos de cacao necesarios

    // Constructor: recibe todos los datos del café y los guarda en los atributos
    public Cafe(String nombre, int gCafe, int gLeche, int gCacao) {
        this.nombre = nombre;   // Asignamos el nombre recibido al atributo de la clase
        this.gCafe = gCafe;     // Asignamos los gramos de café
        this.gLeche = gLeche;   // Asignamos los gramos de leche
        this.gCacao = gCacao;   // Asignamos los gramos de cacao
    }

    // Devuelve una representación en texto del café con todos sus ingredientes
    public String toString() {
        return nombre + " (Café: " + gCafe + "g | Leche: " + gLeche + "g | Cacao: " + gCacao + "g)";
    }
}
