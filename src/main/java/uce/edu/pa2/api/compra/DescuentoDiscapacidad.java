package uce.edu.pa2.api.compra;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoDiscapacidad implements Descuento{

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando descuento Discapacidad 25%");
        double valorADescontar = valor * 0.25;
        return valor - valorADescontar;    
    }
}
