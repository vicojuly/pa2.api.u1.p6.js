package uce.edu.pa2.api.compra;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ImpuestoRUC implements Impuesto{

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando impuesto al RUC: 5%");
        double valorADescontar = valor*0.05;
        return valor - valorADescontar;
    }

}
