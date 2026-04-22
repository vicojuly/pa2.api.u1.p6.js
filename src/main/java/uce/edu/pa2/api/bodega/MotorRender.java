package uce.edu.pa2.api.bodega;

import jakarta.inject.Singleton;

@Singleton
public class MotorRender {

    //Crea el objeto real desde el inicio de la aplicación y lo entrega a los jugadores, 
    //lo que puede consumir más recursos pero garantiza que el objeto esté disponible de inmediato.

    public void renderizar(){
        System.out.println("Renderizando el motor gráfico...");
    }

}
