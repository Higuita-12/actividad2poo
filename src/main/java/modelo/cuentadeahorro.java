package modelo;

public class cuentadeahorro extends cuenta{
    //constructor
    private double interes;

    public cuentadeahorro(String numeroCuenta, double saldo, double interes) {
        super(numeroCuenta,saldo);
        this.interes = interes;
    }

    public double getInteres() {
        return interes;
    }

    public void aplicarInteres() {
        double nuevosaldo = getSaldo() + (getSaldo() * interes);
        setSaldo(nuevosaldo);
    }






    public String infoCuenta() {
        return "Cuenta: " + getNumerocuenta() +
                " | Interés: " + (interes * 100) + "%" +
                " | Saldo actual: " + getSaldo();
    }
}

