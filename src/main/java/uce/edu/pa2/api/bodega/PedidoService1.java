package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.pa2.api.notificador.NotificadorSelector;

@ApplicationScoped
public class PedidoService1 {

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
    
    private NotificadorSelector selector;

    public void registrar(Pedido pedido) {

        System.out.println("Registrando pedido para comprar");
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Producto: " + pedido.getProducto());
        System.out.println("Total: " + pedido.getTotal());
        System.out.println("Guardando en la base de datos");

    }

}