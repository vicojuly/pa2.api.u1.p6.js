package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ComprobantePDF implements ComprobanteStrategy {

    @Override
    public void generar(String datosComprobante) {
        System.out.println("Generando comprobante PDF: " + datosComprobante);
    
    }

}
