package uce.edu.pa2.api.comprobantes;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ComprobanteSelector {

    @Inject
    private ComprobanteFisico comprobanteFisico;

    @Inject 
    private ComprobantePDF comprobantePDF;

    public ComprobanteStrategy seleccionar(String destino) {
        if (destino == null || destino.isEmpty()) {
            return comprobanteFisico;
        } else {
            return comprobantePDF;
        }
    }
}
