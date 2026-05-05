package uce.edu.pa2.api.compra;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;


@ApplicationScoped
public class ProcesadorCompraService {
    /* 
    No se deben poner interfaces ya que dará problemas al acoplar más
    @Inject 
    private DescuentoIVA descuentoIVA;
    */
    @Inject
    private Instance<Descuento> descuentos;
    //va a detectar todas las implementaciones que tiene mi sistema y las trataá como una lista
    //Simula una implementacion de aplicaciones que se van a ir agregando en el futuro
    public void procesar(Compra compra){

        /* 
        MUY ACOPLADA A OTRA CLASE
        double valorAPagar = this.descuentoIVA.aplicar(compra.getSubtotal());
        */
       double total = compra.getSubtotal();

        for (Descuento des : descuentos){

            total = des.aplicar(total);
            
        }
        compra.setTotal(total);
        System.out.println("Su valor a pagar es: " + compra.getTotal());
    }
}
