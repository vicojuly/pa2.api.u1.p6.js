package uce.edu.pa2.api.compra;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ImpuestoIVA implements Impuesto{

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando impuesto IVA: 15%");
        double valorADescontar = valor*0.15;
        return valor - valorADescontar;
    }

}
