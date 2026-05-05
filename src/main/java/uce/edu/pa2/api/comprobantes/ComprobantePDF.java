package uce.edu.pa2.api.comprobantes;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ComprobantePDF implements ComprobanteStrategy {

    @Override
    public void generar(String datosComprobante) {
        System.out.println("Generando comprobante PDF: " + datosComprobante);
    
    }

}
