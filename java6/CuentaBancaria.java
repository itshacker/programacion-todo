package java6;

// ╔══════════════════════════════════════════════════════════════════════╗
// ║                                                                      ║
// ║   EJERCICIO — GESTIÓN DE CUENTA BANCARIA                            ║
// ║                                                                      ║
// ║  Crea una clase CuentaBancaria con los siguientes atributos:         ║
// ║   - titular (String): nombre del dueño de la cuenta                 ║
// ║   - numeroCuenta (String): identificador de la cuenta               ║
// ║   - saldo (double): dinero disponible                               ║
// ║                                                                      ║
// ║  Constructores:                                                      ║
// ║   - Por defecto: saldo inicial 0                                     ║
// ║   - Con parámetros: recibe titular, numeroCuenta y saldo inicial     ║
// ║                                                                      ║
// ║  Métodos:                                                            ║
// ║   - ingresar(cantidad): aumenta el saldo. No puede ser negativa.     ║
// ║     Devuelve true si se hizo, false si no                           ║
// ║   - retirar(cantidad): reduce el saldo. No puede ser negativa        ║
// ║     ni superar el saldo disponible. Devuelve true/false             ║
// ║   - transferir(destino, cantidad): mueve dinero de esta cuenta       ║
// ║     a otra. Solo si hay saldo suficiente. Devuelve true/false       ║
// ║   - mostrarInfo(): muestra titular, número y saldo                   ║
// ║                                                                      ║
// ║  Crea un menú con:                                                   ║
// ║   1. Ingresar dinero                                                 ║
// ║   2. Retirar dinero                                                  ║
// ║   3. Transferir a otra cuenta                                        ║
// ║   4. Ver información de las cuentas                                  ║
// ║   0. Salir                                                           ║
// ╚══════════════════════════════════════════════════════════════════════╝

// Clase que representa una cuenta bancaria individual
public class CuentaBancaria {

    // ─── ATRIBUTOS ───────────────────────────────────────────────────────────

    private String titular;       // Nombre del dueño de la cuenta
    private String numeroCuenta;  // Identificador único de la cuenta, ej: "ES12-0001"
    private double saldo;         // Dinero disponible en la cuenta

    // ─── CONSTRUCTORES ───────────────────────────────────────────────────────

    // Constructor por defecto: saldo empieza en 0
    public CuentaBancaria(String titular, String numeroCuenta) {
        this.titular      = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo        = 0.0; // Sin dinero al abrir la cuenta
    }

    // Constructor con saldo inicial (útil para crear cuentas con dinero ya dentro)
    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular      = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo        = saldoInicial;
    }

    // ─── GETTERS ─────────────────────────────────────────────────────────────

    public String getTitular()      { return titular; }
    public String getNumeroCuenta() { return numeroCuenta; }
    public double getSaldo()        { return saldo; }

    // ─── MÉTODOS ─────────────────────────────────────────────────────────────

    // INGRESAR: añade dinero a la cuenta
    // Devuelve false si la cantidad es 0 o negativa (no tiene sentido ingresar eso)
    public boolean ingresar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("  La cantidad a ingresar debe ser positiva.");
            return false; // Operación no realizada
        }
        saldo += cantidad; // Sumamos al saldo
        System.out.printf("  Ingreso de %.2f€ realizado. Nuevo saldo: %.2f€%n", cantidad, saldo);
        return true; // Operación correcta
    }

    // RETIRAR: saca dinero de la cuenta
    // Devuelve false si la cantidad es negativa o si no hay saldo suficiente
    public boolean retirar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("  La cantidad a retirar debe ser positiva.");
            return false;
        }
        if (cantidad > saldo) {
            // No hay suficiente saldo — avisamos y no hacemos nada
            System.out.printf("  Saldo insuficiente. Saldo actual: %.2f€%n", saldo);
            return false;
        }
        saldo -= cantidad; // Restamos del saldo
        System.out.printf("  Retirada de %.2f€ realizada. Nuevo saldo: %.2f€%n", cantidad, saldo);
        return true;
    }

    // TRANSFERIR: mueve dinero de ESTA cuenta a otra cuenta
    // Internamente hace un retirar() de esta y un ingresar() en la destino
    public boolean transferir(CuentaBancaria destino, double cantidad) {
        // Intentamos retirar de esta cuenta primero
        // Si retirar() devuelve false (sin saldo), no hacemos nada más
        if (retirar(cantidad)) {
            destino.ingresar(cantidad); // Si se pudo retirar, ingresamos en la destino
            System.out.printf("  Transferencia de %.2f€ a la cuenta %s realizada.%n",
                    cantidad, destino.getNumeroCuenta());
            return true;
        }
        System.out.println("  Transferencia cancelada: saldo insuficiente.");
        return false;
    }

    // Muestra la información completa de la cuenta
    public void mostrarInfo() {
        System.out.println("  ┌─────────────────────────────┐");
        System.out.println("  │ Titular:  " + titular);
        System.out.println("  │ Cuenta:   " + numeroCuenta);
        System.out.printf( "  │ Saldo:    %.2f€%n", saldo);
        System.out.println("  └─────────────────────────────┘");
    }
}
