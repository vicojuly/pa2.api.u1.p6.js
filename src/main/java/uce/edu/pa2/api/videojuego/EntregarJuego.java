package uce.edu.pa2.api.videojuego;

import jakarta.annotation.Priority;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(1)
public class EntregarJuego implements PasoCompra {

    @Override
    public void procesar(String nombreJuego) {
        System.out.println("3. Agregando el juego a la biblioteca virtual.");
    }
}
