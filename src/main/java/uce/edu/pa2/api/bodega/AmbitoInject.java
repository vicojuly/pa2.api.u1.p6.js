package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

@Dependent
public class AmbitoInject {

    private int contador = 0;

    public int incrementar() {
        
        return ++contador;
    }
}
