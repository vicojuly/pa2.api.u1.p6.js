package uce.edu.pa2.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.enterprise.inject.spi.CDI;
import jakarta.inject.Inject;
import uce.edu.pa2.api.facturador.FacturaService;


@QuarkusMain
public class Main {

    public static void main(String[] args) {

        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        //MODELOS IoC
        //1.DI

        //@Inject
        //private PedidoService pedidoService;

        //2. Service Locator (Lookup)
        //hace referencia al contenedor para obtener la instancia de la clase
        //private PedidoService pedidoService = CDI.current().select(PedidoService.class).get();

        //la anotación le dice al contenedor que no elimine la clase
        //pero no cooresponde con los beneficios del contenedor 
       
        @Inject
        private PedidoService pedidoService;

        @Inject
        private PagoTarjetaCredito pagoTC;

        @Inject
        private PagoEfectivo pagoE;

        @Override
        public int run(String... args) {
           
            Pedido pedido1 = new Pedido("Pepe Pepin",
                    "Sprite", 25, "vic@gmail.com");
            this.pedidoService.registrar(pedido1, pagoE);;

            System.out.println("--------------------------");
            Pedido pedido2 = new Pedido("Maria",
                    "Cola", 75, "");
            this.pedidoService.registrar(pedido2, pagoTC);

            return 0;



            /* 
            pedidoService.registrar(pedido1);
            Pedido pedido2 = new Pedido("Maria",
                    "Cola", 75, "vic@gmail.com");

            pedidoService.registrar(pedido2);
            Pedido pedido3 = new Pedido("Pepe Pepin",
                    "Sprite", 125, "vic@gmail.com");

            pedidoService.registrar(pedido3);
            

            Factura factura = new Factura("Julia", "Soto", "1234567890", 500);
            this.facturaService.registrar(factura);
           */ 
           
           
        }
    }
}