package uce.edu.pa2.api.videojuego;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(3)
public class ValidarStock implements PasoCompra {
    @Override
    public void procesar(String nombreJuego) {
        System.out.println("1. Validando si quedan copias digitales de: " + nombreJuego);
    }
}
