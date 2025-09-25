package modelo;

import java.util.ArrayList;
import java.util.List;

public class coperativa {
    //se declara un atributo
    private List<socio> socios;

    // constructor
    public coperativa() {
        this.socios = new ArrayList<>();
    }
    //metodo get
    public List<socio> getSocios() {
        return socios;
    }

    //metodo para agregar
    public void agregarsocio(socio socio) {
        socios.add(socio);
    }

    //metdo para listar
    public void listarsocios() {
        socios.stream().map(socio::getNombre).forEach(System.out::println);

    }

}

