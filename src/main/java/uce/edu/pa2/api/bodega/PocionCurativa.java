package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.Dependent;

@Dependent
public class PocionCurativa {

    //se crea una nueva instancia para cada uso, 
    //lo que permite que cada jugador tenga su propia poción curativa sin compartir entre ellos.

    public void curar() {
        System.out.println("Usando poción curativa...");
    }
}
