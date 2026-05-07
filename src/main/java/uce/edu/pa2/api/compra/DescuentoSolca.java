package uce.edu.pa2.api.compra;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(3)
public class DescuentoSolca implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando SOLCA");
        double valorADescontar = valor * 0.20;
        return valor - valorADescontar; 
    }
    

}
