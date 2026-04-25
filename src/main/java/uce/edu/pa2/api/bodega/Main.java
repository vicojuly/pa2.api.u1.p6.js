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
        private ProcesadorVentaService procesadorVentaService;

        @Inject
        private EstadisticasVentasGlobales estadisticasVentasGlobales;

        @Inject
        private ProcesadorVentaService1 procesadorVentaService1;

        @Inject 
        private ProcesadorVentaEnLineaService procesadorVenta;

        @Override
        public int run(String... args) {

            Venta venta1 = new Venta("Julia Vic", 70);
            
            this.procesadorVentaService.procesar(venta1);

            Venta venta2 = new Venta("Carlos Perez", 40);
            this.procesadorVentaService.procesar(venta2);

            Venta venta3 = new Venta("Ana Gomez", 20);
            this.procesadorVentaService.procesar(venta3);

            Venta venta4 = new Venta("Luis Rodriguez", 100);
            this.procesadorVentaService1.procesar(venta4);

            Venta venta5 = new Venta("Maria Lopez", 150);
            this.procesadorVentaService1.procesar(venta5);

            Venta venta6 = new Venta("Pedro Martinez", 80);
            this.procesadorVenta.procesar(venta6);

            this.estadisticasVentasGlobales.mostrarEstadisticasGlobales();
            
            return 0;
        } 
    }
}