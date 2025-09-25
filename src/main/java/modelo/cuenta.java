package modelo;

public class cuenta {

    //atributos
    private String numerocuenta;
    private  double saldo;

    //constructor
    public cuenta(String numerocuenta,double saldo){
        this.numerocuenta = numerocuenta;
        this.saldo = saldo;
    }


    //metodo get
    public double getSaldo() {
        return saldo;
    }
    public String getNumerocuenta() {
        return numerocuenta;
    }

    //set

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // metodo de depositar
    public void depositar(double monto){
            saldo += monto;
    }

    //metodo retirar
    public boolean retirar(double monto) {
        if (monto >saldo){
            System.out.println("No hay saldo suficiente " +monto);
            return false;
        }
        saldo -= monto;
        return  true;
    }
}