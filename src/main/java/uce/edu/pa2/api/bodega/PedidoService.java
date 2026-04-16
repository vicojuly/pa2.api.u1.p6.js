package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PedidoService {

     /* 
     //inyección por constructor 
    private NotificadorMail notificadorMail;

   
     @Inject
    public PedidoService(NotificadorMail notificadorMail) {
        this.notificadorMail = notificadorMail;
    } 

    //inyeccion por atributo
    @Inject
    private NotificadorMail notificadorMail;
    

    //inyeccion por metodo
    private NotificadorMail notificadorMail;

    @Inject
    public void setNotificador(NotificadorMail notificadorMail) {
        this.notificadorMail = notificadorMail;
    }
    */
    
    //inyectar dependencias con selector
    @Inject
    private NotificadorSelector selector;


    public void registrar(Pedido pedido) {

        System.out.println("Registrando pedido");
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Producto: " + pedido.getProducto());
        System.out.println("Total: " + pedido.getTotal());
        System.out.println("Guardando en la base de datos");

        //NotificadorMail n1 = new NotificadorMail(); sin DI

        //Con DI por el contenedor
        Notificador notificador = this.selector.seleccionar(pedido.getTotal());
        notificador.enviar(pedido.getDestino(), "Se ha enviado la notificación");
    }

}