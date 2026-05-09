package uce.edu.ec;

@Auditoria
@Interceptor
@ApplicationScoped
public class AuditoriaInterceptor {

    @AroundInvoke
    public Object auditar(InvocationContext context) throws Exception {
        Object[] parameters = context.getParameters();
        Usuario usuario = (Usuario) parameters[0]; 
        Evento evento = (Evento) parameters[1];

        System.out.println("Auditando: " +usuario.getNombre()+ "evento de tipo:" + evento.getTipoEvento());
        
        return context.proceed();
    }

}
