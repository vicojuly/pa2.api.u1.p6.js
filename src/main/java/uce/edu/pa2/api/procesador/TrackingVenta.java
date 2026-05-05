package uce.edu.pa2.api.procesador;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;

@ApplicationScoped
public class TrackingVenta {
//tracking por pedido
    private long tiempoFinal = 0;
    private long tiempoInicio = 0;
    private long tiempoTotalAcumulado = 0;
    private int numeroOperaciones = 0;

    public void iniciar(){
        this.tiempoInicio = System.currentTimeMillis();
    }

    public void reiniciar(){
        this.tiempoTotalAcumulado = 0;
        this.numeroOperaciones = 0;
    }

    public void finalizar(){
        this.tiempoFinal = System.currentTimeMillis();
        long tiempoEjecucion = this.tiempoFinal - this.tiempoInicio;
    
        this.tiempoTotalAcumulado += tiempoEjecucion;
        this.numeroOperaciones++;

        System.out.println("Tiempo de ejecución: " + tiempoEjecucion + " ms");
        System.out.println("Tiempo total acumulado: " + this.tiempoTotalAcumulado + " ms");
        System.out.println("Número de operaciones: " + this.numeroOperaciones);

    }
}
