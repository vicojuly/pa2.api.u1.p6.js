package uce.edu.ec;


@ApplicationScoped
@Priority(1)
public class AuditoriaSMS implements Auditoria {

    @Override
    public void auditar(Usuario usuario, Evento evento) {
        System.out.println("Auditando: " +usuario.getNombre()+ "evento de tipo:" evento.getTipoEvento() + " por SMS");
    }
}