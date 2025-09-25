package trasaciones;

import modelo.cuenta;

public abstract class retiro implements transaccion{
    public  cuenta  cuenta;
    public double monto;


    public retiro(cuenta cuenta, double monto){
        this.cuenta = cuenta;
        this.monto = monto;
    }
    @Override
    public void ejecutar() {

        try {
            cuenta.retirar(monto);
        } catch (IllegalArgumentException e) {
            System.out.println("Error en el retiro: " + e.getMessage());
        }
    }
}



