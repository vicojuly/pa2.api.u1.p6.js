import jakarta.annotation.Priority;
import uce.edu.ec.Usuario;
import uce.edu.ec.Evento;

@ApplicationScoped
@Priority(3)
public class AuditoriaMailInterceptor implements Auditoria {

    @Override
    public void auditar(Usuario usuario, Evento evento) {
        System.out.println("Auditando: " +usuario.getNombre()+ "evento de tipo:" evento.getTipoEvento() + " por MAIL");
    }

}
