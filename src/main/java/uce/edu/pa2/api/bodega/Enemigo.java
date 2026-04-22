package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class Enemigo {

    @Inject
    private MapaGlobal mapaGlobal;

    @Inject
    private MotorRender motorRender;

    @Inject
    private PocionCurativa pocionCurativa;

    public void mostrarVisionDelEnemigo() {
        System.out.println("--- Visto desde el Enemigo ---");
        System.out.println("Mapa (ApplicationScoped): " + mapaGlobal);
        System.out.println("Motor (Singleton):        " + motorRender);
        System.out.println("Poción (Dependent):       " + pocionCurativa);
    }
}
