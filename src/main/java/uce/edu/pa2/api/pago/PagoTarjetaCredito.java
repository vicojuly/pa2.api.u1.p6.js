package uce.edu.pa2.api.pago;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PagoTarjetaCredito implements PagoStrategy {

    @Override
    public void realizar(double valor) {
        System.out.println("Presenta una pantalla donde pide datos de tarjeta: " + valor);
        System.out.println("Realizando cobro");
   
    }
}
