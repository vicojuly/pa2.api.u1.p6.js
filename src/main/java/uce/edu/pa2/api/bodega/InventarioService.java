package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class InventarioService {
 
    @MedirTiempo
    public void registrarInventario(){
        System.out.println("Registrando inventario");
 
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
 
        System.out.println("Fin del registro del inventario");
    }
 
}