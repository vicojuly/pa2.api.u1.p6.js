package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.pa2.api.comprobantes.ComprobanteSelector;
import uce.edu.pa2.api.comprobantes.ComprobanteStrategy;
import uce.edu.pa2.api.notificador.Notificador;
import uce.edu.pa2.api.notificador.NotificadorSelector;
import uce.edu.pa2.api.pago.PagoStrategy;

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
    
    //inyectar dependencias con selector (lógica de negocio)
    @Inject
    private NotificadorSelector selector;


    @Inject
    private ComprobanteSelector comprobanteSelector;

    //como atributo para que la clase main decida que pago usar
    public void registrar(Pedido pedido, PagoStrategy pago) {

        System.out.println("Registrando pedido");
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Producto: " + pedido.getProducto());
        System.out.println("Total: " + pedido.getTotal());
        System.out.println("Guardando en la base de datos");

        pago.realizar(pedido.getTotal());

        //NotificadorMail n1 = new NotificadorMail(); sin DI
        
        //Con DI por el contenedor
        Notificador notificador = this.selector.seleccionar(pedido.getTotal());
        notificador.enviar(pedido.getDestino(), "Se ha enviado la notificación");
        
        ComprobanteStrategy comprobante = this.comprobanteSelector.seleccionar(pedido.getDestino());
        comprobante.generar("Pedido: " + pedido.getProducto() + " Total: " + pedido.getTotal() + "\nSe envía a: " + pedido.getDestino());
    
    }

}