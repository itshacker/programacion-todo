package java7;

// ╔══════════════════════════════════════════════════════════════════════╗
// ║                                                                      ║
// ║   EJERCICIO — GESTIÓN DE BIBLIOTECA                                 ║
// ║                                                                      ║
// ║  Crea una clase Libro con:                                           ║
// ║   - titulo (String)                                                  ║
// ║   - autor (String)                                                   ║
// ║   - ejemplares (int): copias totales que tiene la biblioteca         ║
// ║   - prestados (int): copias actualmente fuera                        ║
// ║                                                                      ║
// ║  Métodos:                                                            ║
// ║   - prestar(): reduce ejemplares disponibles. Solo si hay alguno.    ║
// ║     Devuelve true/false                                              ║
// ║   - devolver(): aumenta los disponibles. No puede superar el total.  ║
// ║     Devuelve true/false                                              ║
// ║   - disponibles(): devuelve ejemplares - prestados                   ║
// ║                                                                      ║
// ║  Crea una clase Biblioteca con un ArrayList de libros y métodos:     ║
// ║   - añadir libro                                                     ║
// ║   - buscar por título                                                ║
// ║   - mostrar todos                                                    ║
// ║   - mostrar solo los disponibles                                     ║
// ║                                                                      ║
// ║  Menú: 1.Añadir  2.Buscar  3.Prestar  4.Devolver  5.Ver todos       ║
// ║        6.Ver disponibles  0.Salir                                    ║
// ╚══════════════════════════════════════════════════════════════════════╝

public class Libro {

    // ─── ATRIBUTOS ───────────────────────────────────────────────────────────

    private String titulo;      // Título del libro
    private String autor;       // Autor del libro
    private int ejemplares;     // Total de copias que tiene la biblioteca
    private int prestados;      // Cuántas están fuera ahora mismo

    // ─── CONSTRUCTOR ─────────────────────────────────────────────────────────

    public Libro(String titulo, String autor, int ejemplares) {
        this.titulo     = titulo;
        this.autor      = autor;
        this.ejemplares = ejemplares;
        this.prestados  = 0; // Al añadir el libro, ninguno está prestado aún
    }

    // ─── GETTERS ─────────────────────────────────────────────────────────────

    public String getTitulo()    { return titulo; }
    public String getAutor()     { return autor; }
    public int    getEjemplares(){ return ejemplares; }
    public int    getPrestados() { return prestados; }

    // ─── MÉTODOS ─────────────────────────────────────────────────────────────

    // Devuelve cuántos ejemplares están disponibles para prestar ahora mismo
    public int disponibles() {
        return ejemplares - prestados; // Total menos los que están fuera
    }

    // Presta un ejemplar: solo si hay alguno disponible
    public boolean prestar() {
        if (disponibles() <= 0) {
            System.out.println("  No hay ejemplares disponibles de: " + titulo);
            return false; // No se pudo prestar
        }
        prestados++; // Un ejemplar más fuera
        System.out.println("  Préstamo realizado. Quedan " + disponibles() + " disponibles.");
        return true;
    }

    // Devuelve un ejemplar: solo si realmente había alguno prestado
    public boolean devolver() {
        if (prestados <= 0) {
            System.out.println("  No hay ningún ejemplar prestado de: " + titulo);
            return false;
        }
        prestados--; // Un ejemplar menos fuera
        System.out.println("  Devolución realizada. Ahora hay " + disponibles() + " disponibles.");
        return true;
    }

    // ─── toString ────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        return "\"" + titulo + "\" de " + autor
             + " | Total: " + ejemplares
             + " | Prestados: " + prestados
             + " | Disponibles: " + disponibles();
    }
}
