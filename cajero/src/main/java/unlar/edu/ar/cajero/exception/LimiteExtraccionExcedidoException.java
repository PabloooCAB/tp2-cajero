package unlar.edu.ar.cajero.exception;

public class LimiteExtraccionExcedidoException extends Exception {

    public LimiteExtraccionExcedidoException() {
        super("Se superó el límite de extracción ($10,000)");
    }
}   