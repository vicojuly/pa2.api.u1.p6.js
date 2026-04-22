package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class MapaGlobal {

    //Se utiliza para que todos los jugadores tengan acceso a la misma instancia del mapa global
    //y puedan interactuar con el mismo mapa, compartiendo información y recursos.
    //Crea un objeto "cascaron" que llama al objeto original hasta que se necesite realmente 

    public MapaGlobal() {
        System.out.println("Creando el mapa global REAL...");
    }

    public void cargarEntorno() {
        System.out.println("Cargando el entorno del mapa global..." );
    }
}
