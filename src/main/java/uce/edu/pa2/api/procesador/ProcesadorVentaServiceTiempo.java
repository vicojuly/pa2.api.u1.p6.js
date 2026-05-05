
package uce.edu.pa2.api.procesador;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.pa2.api.interceptores.Log;
import uce.edu.pa2.api.interceptores.MedirTiempo;

@ApplicationScoped
public class ProcesadorVentaServiceTiempo {

    @Inject
    private EstadisticasVentasGlobales estadisticasVentasGlobales;  

    @MedirTiempo
    @Log
    public void procesar(Venta venta) {
        //System.out.println("Entró al metodo con los siguientes valores: "+ venta.getCliente());

        System.out.println("Procesando pedido...");
        try{
            Thread.sleep(100); 
        } catch (Exception e) {
          System.out.println(e.getMessage());
        }

        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());
        System.out.println("Fin de la venta");
        //this.reProcesar(venta);
    }

    @MedirTiempo
    public void reProcesar(Venta venta) {

        System.out.println("REProcesando pedido...");
        try{
            Thread.sleep(250); 
        } catch (Exception e) {
          System.out.println(e.getMessage());
        }

        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());
        System.out.println("finalizando el reprocesamiento");
    }
}
