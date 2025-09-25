package trasaciones;

import modelo.cuenta;

public class deposito implements transaccion{
    private  cuenta cuenta;
    private double monto;

    public deposito(cuenta cuenta, double monto){
        this.cuenta = cuenta;
        this.monto = monto;
    }

    @Override
    public void ejecutar() {
        cuenta.depositar(monto);
        System.out.println("Depósito realizado de $" + monto + " en la cuenta " + cuenta.getNumerocuenta());
    }

    @Override
    public double getMonto() {
        return monto;
    }
}
