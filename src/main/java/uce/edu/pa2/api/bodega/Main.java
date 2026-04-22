package uce.edu.pa2.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private MapaGlobal mapaGlobal;

        @Inject
        private MotorRender motorRender;

        @Inject
        private PocionCurativa pocionCurativa;

        @Inject
        private Enemigo enemigo;

        @Override
        public int run(String... args) {

        System.out.println("=== Inicio del juego ===");
        System.out.println("Clase del Mapa:   " + mapaGlobal.getClass().getSimpleName());
        System.out.println("Clase del Motor:  " + motorRender.getClass().getSimpleName());
        
        System.out.println("\n=== Héroe llama al mapa ===");
        // ¡Al llamar a este método, el proxy despertará al objeto real y sonará el constructor!
        mapaGlobal.cargarEntorno(); 

        System.out.println("\n=== Comprobación de memoria ===");
        System.out.println("--- Visto desde el Héroe ---");
        System.out.println("Mapa (ApplicationScoped): " + mapaGlobal);
        System.out.println("Motor (Singleton):        " + motorRender);
        System.out.println("Poción (Dependent):       " + pocionCurativa);
        
        
        System.out.println();
        enemigo.mostrarVisionDelEnemigo();

        System.out.println("\n=== FIN ===");
        return 0;
        } 
    }
}