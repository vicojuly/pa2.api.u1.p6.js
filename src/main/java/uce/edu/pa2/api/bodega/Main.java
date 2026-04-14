package uce.edu.pa2.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import uce.edu.pa2.api.facturador.Factura;
import uce.edu.pa2.api.facturador.FacturaService;

@QuarkusMain
public class Main {

    public static void main(String[] args) {

        Quarkus.run(App.class, args);

    }

    public static class App implements QuarkusApplication {

        @Inject
        private PedidoService pedidoService;

        @Inject
        private FacturaService facturaService;

        @Override
        public int run(String... args) {

            Pedido pedido = new Pedido("Pepe Pepin",
                    "Sprite", 1, "vic@gmail.com");

            this.pedidoService.registrar(pedido);


            /* 
            Factura factura = new Factura("Julia", "Soto", "1234567890", 500);
            this.facturaService.registrar(factura);
            */
           return 0; 
        }
    }
}