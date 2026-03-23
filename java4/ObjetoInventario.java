package java4; // Pertenece a la carpeta java4

// Clase que representa un objeto del inventario del jugador
// Cada objeto viene de un JSON y tiene estos 6 campos
public class ObjetoInventario {

    // ─── ATRIBUTOS ───────────────────────────────────────────────────────────

    private String nombre;      // Nombre del objeto, ej: "Poción de energía"
    private String categoria;   // Tipo de utilidad: recuperacion, cura, mejora, ataque...
    private String contenedor;  // Cómo se almacena: frasco, unidad, cofre...
    private int usos;           // Cuántas veces puede usarse antes de agotarse
    private String elemento;    // Afinidad especial (puede ser null si no tiene)
    private int energia;        // Energía que aporta cada uso

    // ─── CONSTRUCTOR ─────────────────────────────────────────────────────────

    // Recibe los 6 campos del JSON y los almacena en los atributos
    public ObjetoInventario(String nombre, String categoria, String contenedor,
                             int usos, String elemento, int energia) {
        this.nombre     = nombre;
        this.categoria  = categoria;
        this.contenedor = contenedor;
        this.usos       = usos;
        this.elemento   = elemento; // Puede llegar como null, lo guardamos tal cual
        this.energia    = energia;
    }

    // ─── GETTERS Y SETTER ────────────────────────────────────────────────────

    public String getNombre()     { return nombre; }
    public String getCategoria()  { return categoria; }
    public String getContenedor() { return contenedor; }
    public int    getUsos()       { return usos; }
    public String getElemento()   { return elemento; }
    public int    getEnergia()    { return energia; }

    // Solo necesitamos setter para usos porque es el único campo que cambia
    // cuando el jugador usa el objeto (se reduce en 1 cada vez)
    public void setUsos(int usos) { this.usos = usos; }

    // ─── toString ────────────────────────────────────────────────────────────

    // Representación legible del objeto para cuando lo imprimimos
    @Override
    public String toString() {
        // Si elemento es null mostramos "ninguno" para que quede más claro
        String elem = (elemento != null) ? elemento : "ninguno";
        return "[" + nombre + " | cat: " + categoria + " | usos: " + usos
             + " | energía/uso: " + energia + " | elemento: " + elem + "]";
    }
}