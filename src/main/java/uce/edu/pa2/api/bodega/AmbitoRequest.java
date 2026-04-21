package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.context.control.ActivateRequestContext;

@RequestScoped
public class AmbitoRequest {
    private int contador = 0;

   
    public int incrementar() {
        return ++contador;
    }   
}
