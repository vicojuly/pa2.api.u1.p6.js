package uce.edu.pa2.api.videojuego;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(2)
public class ProcesarPago implements PasoCompra{

    @Override
    public void procesar(String nombreJuego) {
        System.out.println("2. Descontando el precio del juego al usuario...");
    }
}
