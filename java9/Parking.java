package java9;

// ╔══════════════════════════════════════════════════════════════════════╗
// ║                                                                      ║
// ║   EJERCICIO — GESTIÓN DE PARKING                                    ║
// ║                                                                      ║
// ║  Crea una clase Coche con:                                           ║
// ║   - matricula (String)                                               ║
// ║   - marca (String)                                                   ║
// ║   - horaEntrada (int): hora en formato 0-23                          ║
// ║                                                                      ║
// ║  Crea una clase Parking con:                                         ║
// ║   - capacidad máxima (ej: 10 plazas)                                 ║
// ║   - ArrayList de coches dentro                                       ║
// ║   - precioPorHora (double)                                           ║
// ║   - totalRecaudado (double)                                          ║
// ║                                                                      ║
// ║  Métodos:                                                            ║
// ║   - entrar(matricula, marca, horaEntrada): aparca el coche           ║
// ║   - salir(matricula, horaSalida): calcula precio y libera la plaza   ║
// ║   - mostrarOcupados(): lista los coches dentro                       ║
// ║   - plazasLibres(): cuántas plazas quedan                            ║
// ║   - totalRecaudado(): muestra lo recaudado                           ║
// ║                                                                      ║
// ║  Menú: 1.Entrar  2.Salir  3.Ver ocupados  4.Plazas libres           ║
// ║        5.Recaudación  0.Salir                                        ║
// ╚══════════════════════════════════════════════════════════════════════╝

import java.util.ArrayList;
import java.util.Scanner;

// Clase que representa un coche aparcado en el parking
class Coche {

    private String matricula;    // Matrícula única del coche, ej: "1234ABC"
    private String marca;        // Marca del coche, ej: "Toyota"
    private int horaEntrada;     // Hora a la que entró, ej: 9 (las 9:00)

    public Coche(String matricula, String marca, int horaEntrada) {
        this.matricula   = matricula;
        this.marca       = marca;
        this.horaEntrada = horaEntrada;
    }

    public String getMatricula()  { return matricula; }
    public String getMarca()      { return marca; }
    public int    getHoraEntrada(){ return horaEntrada; }

    @Override
    public String toString() {
        return matricula + " (" + marca + ") - Entró a las " + horaEntrada + ":00";
    }
}

// Clase principal que gestiona el parking
public class Parking {

    private ArrayList<Coche> cochesAparcados; // Coches que hay dentro ahora mismo
    private int capacidad;        // Plazas totales del parking
    private double precioPorHora; // Lo que cobra por cada hora aparcado
    private double totalRecaudado;// Dinero acumulado desde que abrió el parking

    public Parking(int capacidad, double precioPorHora) {
        this.cochesAparcados = new ArrayList<>();
        this.capacidad        = capacidad;
        this.precioPorHora    = precioPorHora;
        this.totalRecaudado   = 0.0;
    }

    // Busca un coche por matrícula dentro del parking
    private Coche buscarCoche(String matricula) {
        for (int i = 0; i < cochesAparcados.size(); i++) {
            if (cochesAparcados.get(i).getMatricula().equalsIgnoreCase(matricula)) {
                return cochesAparcados.get(i); // Encontrado
            }
        }
        return null; // No estaba dentro
    }

    // Hace entrar un coche al parking si hay plaza libre
    public void entrar(String matricula, String marca, int horaEntrada) {
        if (cochesAparcados.size() >= capacidad) {
            System.out.println("  Parking completo. No hay plazas libres.");
            return;
        }
        if (buscarCoche(matricula) != null) {
            System.out.println("  Ese coche ya está dentro del parking.");
            return;
        }
        cochesAparcados.add(new Coche(matricula, marca, horaEntrada));
        System.out.println("  Coche " + matricula + " aparcado. Plazas libres: " + plazasLibres());
    }

    // Hace salir un coche, calcula lo que debe pagar y lo cobra
    public void salir(String matricula, int horaSalida) {
        Coche c = buscarCoche(matricula);
        if (c == null) {
            System.out.println("  Ese coche no está en el parking.");
            return;
        }
        // Calculamos las horas que estuvo aparcado
        int horas = horaSalida - c.getHoraEntrada();
        if (horas <= 0) horas = 1; // Mínimo cobramos 1 hora

        double importe = horas * precioPorHora; // Precio total a pagar
        totalRecaudado += importe;              // Añadimos a la recaudación total

        cochesAparcados.remove(c); // Sacamos el coche de la lista
        System.out.printf("  Coche %s: %d hora(s) → %.2f€. ¡Hasta pronto!%n",
                matricula, horas, importe);
    }

    // Devuelve cuántas plazas quedan libres
    public int plazasLibres() {
        return capacidad - cochesAparcados.size();
    }

    // Muestra los coches que hay dentro ahora mismo
    public void mostrarOcupados() {
        if (cochesAparcados.isEmpty()) {
            System.out.println("  El parking está vacío.");
            return;
        }
        System.out.println("  --- Coches dentro ---");
        for (int i = 0; i < cochesAparcados.size(); i++) {
            System.out.println("  " + (i+1) + ". " + cochesAparcados.get(i));
        }
    }

    // ─── MENÚ ────────────────────────────────────────────────────────────────

    public void menu() {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        do {
            System.out.println("\n================================");
            System.out.println("           PARKING");
            System.out.println("  Plazas: " + cochesAparcados.size() + "/" + capacidad);
            System.out.println("================================");
            System.out.println("  1. Entrar coche");
            System.out.println("  2. Salir coche");
            System.out.println("  3. Ver coches aparcados");
            System.out.println("  4. Plazas libres");
            System.out.println("  5. Ver recaudación total");
            System.out.println("  0. Salir");
            System.out.println("================================");
            System.out.print("  Opción: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                sc.nextLine();
                System.out.print("  Matrícula: ");
                String mat = sc.nextLine();
                System.out.print("  Marca: ");
                String marca = sc.nextLine();
                System.out.print("  Hora de entrada (0-23): ");
                int hora = sc.nextInt();
                entrar(mat, marca, hora);

            } else if (opcion == 2) {
                sc.nextLine();
                System.out.print("  Matrícula del coche que sale: ");
                String mat = sc.nextLine();
                System.out.print("  Hora de salida (0-23): ");
                int hora = sc.nextInt();
                salir(mat, hora);

            } else if (opcion == 3) {
                mostrarOcupados();

            } else if (opcion == 4) {
                System.out.println("  Plazas libres: " + plazasLibres() + "/" + capacidad);

            } else if (opcion == 5) {
                System.out.printf("  Total recaudado: %.2f€%n", totalRecaudado);

            } else if (opcion == 0) {
                System.out.println("  ¡Hasta luego!");

            } else {
                System.out.println("  Opción no válida.");
            }

        } while (opcion != 0);
        sc.close();
    }

    public static void main(String[] args) {
        // Parking con 10 plazas y 2€/hora
        new Parking(10, 2.0).menu();
    }
}
