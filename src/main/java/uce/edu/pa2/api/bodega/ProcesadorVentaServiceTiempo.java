
package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorVentaServiceTiempo {

    @Inject
    private EstadisticasVentasGlobales estadisticasVentasGlobales;  

    @MedirTiempo
    public void procesar(Venta venta) {

        System.out.println("Procesando pedido...");
        try{
            Thread.sleep(100); 
        } catch (Exception e) {
          System.out.println(e.getMessage());
        }

        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());
        System.out.println("fin");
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
