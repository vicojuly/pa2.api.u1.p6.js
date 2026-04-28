package uce.edu.pa2.api.bodega;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;


@MedirTiempo //vincula la clase con la clase de la anotación 
@Interceptor
public class MedirTiempoInterceptor {
    //debe lanzar una excepcion y recibir el argumento
    @AroundInvoke //el método se ejecutará alrededor de la ejecución del método interceptor 
    public Object medir(InvocationContext context) throws Exception {

        System.out.println("Se ejecutó antes del método");
        long inicio = System.currentTimeMillis();

        Object resultado = context.proceed(); //ejecuta el método interceptado, es decir, el método al que se le aplicó la anotación @MedirTiempo
        //si no se llama a este método, el método interceptado no se ejecutará y se interrumpirá el flujo normal de la aplicación
        
        long fin = System.currentTimeMillis(); 
        long tiempoTranscurrido = fin - inicio;
        System.out.println("Tiempo transcurrido: " + tiempoTranscurrido + " ms");
        
        return resultado; //devuelve el resultado del método interceptado

    }
}
