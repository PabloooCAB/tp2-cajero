package unlar.edu.ar.cajero.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import unlar.edu.ar.cajero.model.CuentaBancaria;
import unlar.edu.ar.cajero.model.TipoTransaccion;
import unlar.edu.ar.cajero.exception.*;

public class CajeroService {


    public void depositar(CuentaBancaria cuenta, double monto) throws CuentaInactivaException {

        cuenta.depositar(monto);

        String log = construirLog(TipoTransaccion.DEPOSITO, monto, cuenta.consultarSaldo());
        cuenta.agregarHistorial(log);
    }


    public void extraer(CuentaBancaria cuenta, double monto)
            throws CuentaInactivaException, SaldoInsuficienteException, LimiteExtraccionExcedidoException {

        cuenta.extraer(monto);

        String log = construirLog(TipoTransaccion.EXTRACCION, monto, cuenta.consultarSaldo());
        cuenta.agregarHistorial(log);
    }


    public void transferir(CuentaBancaria origen, CuentaBancaria destino, double monto)
            throws CuentaInactivaException, SaldoInsuficienteException, LimiteExtraccionExcedidoException {

        origen.extraer(monto);
        destino.depositar(monto);

        String logOrigen = construirLog(
                TipoTransaccion.TRANSFERENCIA,
                monto,
                origen.consultarSaldo()
        );

        origen.agregarHistorial(logOrigen + " -> Enviado a " + destino.getNumeroCuenta());

        String logDestino = construirLog(
                TipoTransaccion.TRANSFERENCIA,
                monto,
                destino.consultarSaldo()
        );

        destino.agregarHistorial(logDestino + " -> Recibido de " + origen.getNumeroCuenta());
    }


    public double consultarSaldo(CuentaBancaria cuenta) throws CuentaInactivaException {
        return cuenta.consultarSaldo();
    }


    private String construirLog(TipoTransaccion tipo, double monto, double saldo) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        StringBuilder sb = new StringBuilder();

        sb.append("[")
          .append(LocalDateTime.now().format(formatter))
          .append("] ")
          .append(tipo)
          .append(": $")
          .append(String.format("%,.2f", monto))
          .append(" | Saldo: $")
          .append(String.format("%,.2f", saldo));

        return sb.toString();
    }
}