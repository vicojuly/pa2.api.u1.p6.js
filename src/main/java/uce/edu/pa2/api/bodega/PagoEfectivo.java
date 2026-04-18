package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PagoEfectivo implements PagoStrategy {

    @Override
    public void realizar(double valor) {
        System.out.println("Presenta una pantalla pago efectivo " + valor);
        System.out.println("Cobro realizado");
    }

}
