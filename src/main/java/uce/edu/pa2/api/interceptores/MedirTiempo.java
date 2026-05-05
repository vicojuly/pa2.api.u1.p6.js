package uce.edu.pa2.api.interceptores;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import jakarta.interceptor.InterceptorBinding;

@InterceptorBinding //para que sea interceptor
@Target({ElementType.METHOD, ElementType.TYPE}) // Se puede aplicar a métodos
@Retention(RetentionPolicy.RUNTIME) // La anotación estará disponible en tiempo de ejecución
public @interface MedirTiempo {

}
