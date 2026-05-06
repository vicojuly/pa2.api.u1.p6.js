package uce.edu.pa2.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import uce.edu.pa2.api.compra.Compra;
import uce.edu.pa2.api.compra.ProcesadorCompraService;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private ProcesadorCompraService compraService;

        @Override
        public int run(String... args) {

            System.out.println("La compra a realizar es: ");
            Compra compra = new Compra("Pepito Perez", 100.0);
                    System.out.println("Nombre: " +compra.getCliente() + "\nSubtotal: "+ compra.getSubtotal());
            this.compraService.procesar(compra);

            
            return 0;
        } 
    }
}