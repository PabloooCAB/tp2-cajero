package unlar.edu.ar.cajero.exception;

public class CuentaInactivaException extends Exception {

    public CuentaInactivaException() {
        super("La cuenta está inactiva");
    }

}