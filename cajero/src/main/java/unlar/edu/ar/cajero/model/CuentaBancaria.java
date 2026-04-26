package unlar.edu.ar.cajero.model;

import java.util.ArrayList;

import unlar.edu.ar.cajero.exception.*;

public class CuentaBancaria {

    private final String numeroCuenta;
    private double saldo;
    private String titular;
    private boolean activa;
    private ArrayList<String> historial;

    public CuentaBancaria(String numeroCuenta, String titular, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldoInicial;
        this.activa = true;
        this.historial = new ArrayList<>();
    }


    public void depositar(double monto) throws CuentaInactivaException {
        if (!activa) {
            throw new CuentaInactivaException();
        }

        if (monto <= 0) {
            System.out.println("Monto inválido");
            return;
        }

        saldo += monto;
    }


    public void extraer(double monto)
            throws CuentaInactivaException, SaldoInsuficienteException, LimiteExtraccionExcedidoException {

        if (!activa) {
            throw new CuentaInactivaException();
        }

        if (monto > 10000) {
            throw new LimiteExtraccionExcedidoException();
        }

        if (saldo < monto) {
            throw new SaldoInsuficienteException();
        }

        saldo -= monto;
    }


    public void agregarHistorial(String log) {
        historial.add(log);
    }


    public double consultarSaldo() throws CuentaInactivaException {
        if (!activa) {
            throw new CuentaInactivaException();
        }

        return saldo;
    }


    public void mostrarHistorial() {
        if (historial.isEmpty()) {
            System.out.println("No hay movimientos");
            return;
        }

        System.out.println("\n--- HISTORIAL ---");
        for (String h : historial) {
            System.out.println(h);
        }
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }
}