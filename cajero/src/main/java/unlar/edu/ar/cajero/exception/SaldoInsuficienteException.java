package unlar.edu.ar.cajero.exception;

public class SaldoInsuficienteException extends Exception {

    public SaldoInsuficienteException() {
        super("Saldo insuficiente para realizar la operación");
    }

}