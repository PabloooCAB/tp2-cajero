package unlar.edu.ar.cajero.ui;

import java.util.InputMismatchException;
import java.util.Scanner;

import unlar.edu.ar.cajero.model.CuentaBancaria;
import unlar.edu.ar.cajero.service.CajeroService;
import unlar.edu.ar.cajero.exception.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CajeroService service = new CajeroService();


        CuentaBancaria c1 = new CuentaBancaria("001", "Pablo", 10000);
        CuentaBancaria c2 = new CuentaBancaria("002", "Jorge", 5000);
        CuentaBancaria c3 = new CuentaBancaria("003", "Maximiliano", 2000);

        boolean salir = false;

        while (!salir) {

            System.out.println("\n=== CAJERO AUTOMATICO ===");
            System.out.println("1. Depositar");
            System.out.println("2. Extraer");
            System.out.println("3. Transferir");
            System.out.println("4. Consultar saldo");
            System.out.println("5. Ver historial");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");

            int opcion = -1;

            try {
                opcion = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida");
                sc.next();
                continue;
            }

            try {
                switch (opcion) {

                    case 1 -> {
                        System.out.print("Cuenta (1,2,3): ");
                        int c = sc.nextInt();

                        System.out.print("Monto: ");
                        double monto = sc.nextDouble();

                        CuentaBancaria cuenta = obtenerCuenta(c, c1, c2, c3);
                        service.depositar(cuenta, monto);

                        System.out.println("Depósito exitoso");
                    }

                    case 2 -> {
                        System.out.print("Cuenta (1,2,3): ");
                        int c = sc.nextInt();

                        System.out.print("Monto: ");
                        double monto = sc.nextDouble();

                        CuentaBancaria cuenta = obtenerCuenta(c, c1, c2, c3);
                        service.extraer(cuenta, monto);

                        System.out.println("Extracción exitosa");
                    }

                    case 3 -> {
                        System.out.print("Cuenta origen (1,2,3): ");
                        int o = sc.nextInt();

                        System.out.print("Cuenta destino (1,2,3): ");
                        int d = sc.nextInt();

                        System.out.print("Monto: ");
                        double monto = sc.nextDouble();

                        CuentaBancaria origen = obtenerCuenta(o, c1, c2, c3);
                        CuentaBancaria destino = obtenerCuenta(d, c1, c2, c3);

                        service.transferir(origen, destino, monto);

                        System.out.println("Transferencia exitosa");
                    }

                    case 4 -> {
                        System.out.print("Cuenta (1,2,3): ");
                        int c = sc.nextInt();

                        CuentaBancaria cuenta = obtenerCuenta(c, c1, c2, c3);

                        double saldo = service.consultarSaldo(cuenta);

                        System.out.printf("Saldo: $%,.2f\n", saldo);
                    }

                    case 5 -> {
                        System.out.print("Cuenta (1,2,3): ");
                        int c = sc.nextInt();

                        CuentaBancaria cuenta = obtenerCuenta(c, c1, c2, c3);

                        cuenta.mostrarHistorial();
                    }

                    case 0 -> {
                        salir = true;
                        System.out.println("Saliendo...");
                    }

                    default -> System.out.println("Opción inválida");
                }

            } catch (CuentaInactivaException |
                     SaldoInsuficienteException |
                     LimiteExtraccionExcedidoException e) {

                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }


    private static CuentaBancaria obtenerCuenta(int opcion,
                                                CuentaBancaria c1,
                                                CuentaBancaria c2,
                                                CuentaBancaria c3) {

        return switch (opcion) {
            case 1 -> c1;
            case 2 -> c2;
            case 3 -> c3;
            default -> throw new IllegalArgumentException("Cuenta inválida");
        };
    }
}