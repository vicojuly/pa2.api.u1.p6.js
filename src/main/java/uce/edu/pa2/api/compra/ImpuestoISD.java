package uce.edu.pa2.api.compra;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ImpuestoISD implements Impuesto{

    @Override
    public double aplicar(double valor) {
System.out.println("Aplicando impuesto ISD: 10%");
        double valorADescontar = valor*0.10;
        return valor - valorADescontar;
    }
    

}
