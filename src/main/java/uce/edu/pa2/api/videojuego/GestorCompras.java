package uce.edu.pa2.api.videojuego;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;

@ApplicationScoped
public class GestorCompras {

    @Inject
    private Instance<PasoCompra> pasoCompra;

    public void ejecutarCompra(String juego) {
        System.out.println("\nProcesando orden para: " + juego);
        
        
        for (PasoCompra paso : pasoCompra) {
            paso.procesar(juego);
        }
    }
}
