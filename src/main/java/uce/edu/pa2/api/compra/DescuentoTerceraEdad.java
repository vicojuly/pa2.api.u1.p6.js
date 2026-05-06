package uce.edu.pa2.api.compra;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoTerceraEdad implements Descuento{

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando DESCUENTO TERCERA EDAD: 50%");
        double valorADescontar = valor * 0.50;
        return valor - valorADescontar;    
    }
}
