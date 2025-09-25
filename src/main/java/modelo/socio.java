package modelo;

import java.util.ArrayList;
import java.util.List;

public class socio {

    //atributos
    private String nombre;
    private String cedula;
    private List<cuenta> cuentas;

    // construtor
    public socio(String nombre, String cedula) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.cuentas = new ArrayList<>();
    }

    //metodos get
    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public List<cuenta> getCuentas() {
        return cuentas;
    }

    public void agregarcuenta(cuenta cuenta) {
        boolean existe = cuentas.stream()
                .anyMatch(c -> c.getNumerocuenta().equals(cuenta.getNumerocuenta()));
        if (existe) {
            System.out.println("El numero de cuenta ya existe para este socio ");
        }else {
            cuentas.add(cuenta);
        }
    }
}