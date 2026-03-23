package java6;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creamos dos cuentas de ejemplo para poder probar la transferencia
        // Una con saldo inicial y otra vacía
        CuentaBancaria cuenta1 = new CuentaBancaria("Carlos García",  "ES12-0001", 500.0);
        CuentaBancaria cuenta2 = new CuentaBancaria("Laura Martínez", "ES12-0002"); // Saldo 0

        int opcion = -1;

        do {
            System.out.println("\n================================");
            System.out.println("       BANCO JAVA S.A.");
            System.out.println("================================");
            System.out.println("  1. Ingresar dinero");
            System.out.println("  2. Retirar dinero");
            System.out.println("  3. Transferir entre cuentas");
            System.out.println("  4. Ver información de las cuentas");
            System.out.println("  0. Salir");
            System.out.println("================================");
            System.out.print("  Opción: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                // Preguntamos a qué cuenta y cuánto
                System.out.println("  ¿A qué cuenta? (1 = " + cuenta1.getTitular()
                        + " / 2 = " + cuenta2.getTitular() + ")");
                int c = sc.nextInt();
                System.out.print("  Cantidad a ingresar: ");
                double cantidad = sc.nextDouble();

                if (c == 1)      cuenta1.ingresar(cantidad);
                else if (c == 2) cuenta2.ingresar(cantidad);
                else             System.out.println("  Cuenta no válida.");

            } else if (opcion == 2) {
                System.out.println("  ¿De qué cuenta? (1 = " + cuenta1.getTitular()
                        + " / 2 = " + cuenta2.getTitular() + ")");
                int c = sc.nextInt();
                System.out.print("  Cantidad a retirar: ");
                double cantidad = sc.nextDouble();

                if (c == 1)      cuenta1.retirar(cantidad);
                else if (c == 2) cuenta2.retirar(cantidad);
                else             System.out.println("  Cuenta no válida.");

            } else if (opcion == 3) {
                System.out.println("  ¿Origen de la transferencia? (1 = " + cuenta1.getTitular()
                        + " / 2 = " + cuenta2.getTitular() + ")");
                int origen = sc.nextInt();
                System.out.print("  Cantidad a transferir: ");
                double cantidad = sc.nextDouble();

                // Transferimos de origen a la otra cuenta
                if (origen == 1)      cuenta1.transferir(cuenta2, cantidad);
                else if (origen == 2) cuenta2.transferir(cuenta1, cantidad);
                else                  System.out.println("  Cuenta no válida.");

            } else if (opcion == 4) {
                System.out.println("\n  --- Cuenta 1 ---");
                cuenta1.mostrarInfo();
                System.out.println("  --- Cuenta 2 ---");
                cuenta2.mostrarInfo();

            } else if (opcion == 0) {
                System.out.println("  ¡Hasta luego!");

            } else {
                System.out.println("  Opción no válida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}

