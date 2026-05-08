package uce.edu.pa2.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import uce.edu.pa2.api.compra.Compra;
import uce.edu.pa2.api.compra.ProcesadorCompraService;
import uce.edu.pa2.api.videojuego.GestorCompras;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private GestorCompras gestorCompra;

        @Override
        public int run(String... args) {
            System.out.println("=== SISTEMA DE TIENDA INICIADO ===");

            // Simplemente le pasas cualquier juego y el Gestor hace el resto
            gestorCompra.ejecutarCompra("The Binding of Isaac");
            gestorCompra.ejecutarCompra("Genshin Impact");
            gestorCompra.ejecutarCompra("Egg, Inc.");

            System.out.println("\n=== TODAS LAS COMPRAS FINALIZADAS ===");
            return 0;
            
           
        } 
    }
}