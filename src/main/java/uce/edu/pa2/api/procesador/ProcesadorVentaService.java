package uce.edu.pa2.api.procesador;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorVentaService {

    // recibe/procesa ventas (no guarda estados) BEAN DE NEGOCIO
    // aqui como inyecto trakingVenta, se crea un objeto
    @Inject
    private TrackingVenta trackingVenta;

    @Inject
    private EstadisticasVentasGlobales estadisticasVentasGlobales;

    public void procesar(Venta venta) {

        // this.trackingVenta.reiniciar();

        this.trackingVenta.iniciar();
        // iniciar venta
        System.out.println("Procesando venta: ");
        // consultar el stock del item
        // consultar en base de datos
        // finalizar venta
        // simulación de tiempo de demora
        try {
            Thread.sleep(100); // Simula un retraso de 1 segundo
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        this.trackingVenta.finalizar();

        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());

    }
}
