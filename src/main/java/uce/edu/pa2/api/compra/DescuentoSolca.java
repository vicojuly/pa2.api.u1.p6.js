package uce.edu.pa2.api.compra;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoSolca implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando descuento SOLCA: 30%");
        double valorADescontar = valor * 0.30;
        return valor - valorADescontar; 
    }
    

}
