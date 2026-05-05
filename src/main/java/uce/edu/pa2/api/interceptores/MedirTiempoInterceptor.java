package uce.edu.pa2.api.interceptores;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;


@MedirTiempo //vincula la clase con la clase de la anotación 
@Interceptor
//dar prioridad a un interceptor para que se ejecute primero
@Priority(2)
public class MedirTiempoInterceptor {
    //debe lanzar una excepcion y recibir el argumento
    @AroundInvoke //el método se ejecutará alrededor de la ejecución del método interceptor 
    public Object medir(InvocationContext context) throws Exception {

        System.out.println("Se ejecutó MedirIntercep antes del método");
        System.out.println("Metodo interceptado: "+context.getMethod().getName());
        long inicio = System.currentTimeMillis();

        Object resultado = context.proceed(); //ejecuta el método interceptado, es decir, el método al que se le aplicó la anotación @MedirTiempo
        //si no se llama a este método, el método interceptado no se ejecutará y se interrumpirá el flujo normal de la aplicación
        
        long fin = System.currentTimeMillis(); 
        long tiempoTranscurrido = fin - inicio;
        System.out.println("Tiempo transcurrido: " + tiempoTranscurrido + " ms");
        
        return resultado; //devuelve el resultado del método interceptado

    }
}
