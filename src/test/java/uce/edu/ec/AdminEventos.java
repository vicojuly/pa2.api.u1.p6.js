package uce.edu.ec;

@ApplicationScoped
public class AdminEventos {

    @Inject
    private AuditoriaInterceptor auditoriaInterceptor;
    @Auditoria
    public void registrarEvento(Usuario usuario, Evento evento) {
        System.out.println("Registrando evento: " + evento.getTipoEvento() + " para el usuario: " + usuario.getNombre());
        System.out.println("Comenzando auditoria...");
        
    }
}
