package app;

import modelo.coperativa;

import modelo.*;
import trasaciones.*;

import java.util.Scanner;

public class main {

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
       coperativa coope = new coperativa();

        System.out.print("¿Cuántos socios desea registrar? ");
        int numSocios = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        for (int i = 0; i < numSocios; i++) {
            System.out.println("\n=== Registro del socio " + (i + 1) + " ===");
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Cédula: ");
            String cedula = sc.nextLine();

            socio socio = new socio(nombre, cedula);

            System.out.print("¿Cuántas cuentas de ahorro desea abrir para este socio? ");
            int numCuentas = sc.nextInt();
            sc.nextLine();

            for (int j = 0; j < numCuentas; j++) {
                System.out.println("Cuenta #" + (j + 1));
                System.out.print("Número de cuenta: ");
                String numCuenta = sc.nextLine();
                System.out.print("Saldo inicial: ");
                double saldo = sc.nextDouble();
                System.out.print("Interés (ej: 0.05 para 5%): ");
                double interes = sc.nextDouble();
                sc.nextLine();

                try {
                    cuentadeahorro cuenta = new cuentadeahorro(numCuenta, saldo, interes);
                    socio.agregarcuenta(cuenta);
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }

            coope.agregarsocio(socio);
        }

        // === Operaciones ===
        System.out.println("\n=== Operaciones ===");
        System.out.print("Digite número de cuenta para depósito: ");
        String cuentaDep = sc.nextLine();
        System.out.print("Monto a depositar: ");
        double montoDep = sc.nextDouble();
        sc.nextLine();

        coope.getSocios().stream()
                .flatMap(s -> s.getCuentas().stream())
                .findFirst()
                .ifPresent(c -> {
                    transaccion dep = new deposito(c, montoDep);
                    dep.ejecutar();
                });

        System.out.print("\nDigite número de cuenta para retiro: ");
        String cuentaRet = sc.nextLine();
        System.out.print("Monto a retirar: ");
        double montoRet = sc.nextDouble();
        sc.nextLine();

        coope.getSocios().stream()
                .flatMap(s -> s.getCuentas().stream())
                .filter(c -> c.getNumerocuenta().equals(cuentaRet))
                .findFirst()
                .ifPresent(c -> {
                    transaccion ret = new retiro(c, montoRet) {
                        @Override
                        public double getMonto() {
                            return 0;
                        }
                    };
                    ret.ejecutar();
                });

        // === Aplicar interés a todas las cuentas ===
        coope.getSocios().forEach(s ->
                s.getCuentas().forEach(c -> {
                    if (c instanceof cuentadeahorro) {//conprueba si la cuenta existe
                        ((cuentadeahorro) c).aplicarInteres();
                    }
                })
        );

        // === Reportes con programación funcional ===
        System.out.println("\n=== Socios registrados ===");
        coope.getSocios().stream()
                .map(socio::getNombre)
                .forEach(System.out::println);

        System.out.println("\n=== Cuentas con saldo mayor a $500000 ===");
        coope.getSocios().stream()
                .flatMap(s -> s.getCuentas().stream())
                .filter(c -> c.getSaldo() > 500000) // saber si en cuanta al alguna con un saldo mayor
                .forEach(c -> System.out.println("Cuenta: " + c.getNumerocuenta() + " - Saldo: $" + c.getSaldo()));

        System.out.println("\n=== Total dinero en la cooperativa ===");
        double total = coope.getSocios().stream()// recorrer la lista socios
                .flatMap(s -> s.getCuentas().stream())//para aceder a la cuenta de los socios
                .map(cuenta::getSaldo)// obtner el saldo
                .reduce(0.0, Double::sum);// uso de reduce para la suma del saldo des cero
        System.out.println("Total: $" + total);

        sc.close();
    }
}
