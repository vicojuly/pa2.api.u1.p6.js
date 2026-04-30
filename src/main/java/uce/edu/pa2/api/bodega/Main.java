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
        private ProcesadorVentaServiceTiempo procesadorVentaService;

        @Inject
        private InventarioService inventario;

        @Override
        public int run(String... args) {

            Venta venta1 = new Venta("Julia Vic", 70);
            this.procesadorVentaService.procesar(venta1);
            //this.procesadorVentaService.reProcesar(venta1);
            //this.inventario.registrarInventario();
            
            return 0;
        } 
    }
}