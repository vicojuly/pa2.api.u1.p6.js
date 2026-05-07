package uce.edu.pa2.api.compra;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(1)
//PRIORITY REGISTRA EL ORDEN EN EL QUE SE GUARDA, NO EN EL QUE SE EJECUTAN 
//EL ORDEN DE EJECUCIÓN ES EL ÚLTIMO VA PRIMERO
public class DescuentoTerceraEdad implements Descuento{

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando DESCUENTO TERCERA EDAD");
        double valorADescontar = valor * 0.50;
        return valor - valorADescontar;    
    }
}
