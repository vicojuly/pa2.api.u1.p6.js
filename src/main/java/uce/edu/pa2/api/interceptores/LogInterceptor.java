package uce.edu.pa2.api.interceptores;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import uce.edu.pa2.api.procesador.Venta;


@MedirTiempo //vincula la clase con la clase de la anotación 
@Interceptor
@Priority(1) //prioridad para interceptar el método a aplicar
public class LogInterceptor {
    @AroundInvoke  
    public Object medir(InvocationContext context) throws Exception {

        System.out.println("Se ejecutó LOG antes del método");
        System.out.println("Metodo interceptado: "+ context.getMethod().getName());
        
        //args = argumentos del método a interceptar
        Object[] args = context.getParameters();
        for(int i=0; i <args.length ; i++){
            System.out.println("Argumento: " + args[i]);
            Object obj = args[i];
            Venta venta = (Venta) obj;
            System.out.println(venta.getCliente());
            System.out.println(venta.getTotal());
        }

        Object resultado = context.proceed(); 
        
        return resultado; 
    }
}
