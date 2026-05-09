package uce.edu.ec;


@ApplicationScoped
@Priority(2)
public class AuditoriaMemorando implements Auditoria {

    @Override
    public void auditar(Usuario usuario, Evento evento) {
        System.out.println("Auditando: " +usuario.getNombre()+ "evento de tipo:" evento.getTipoEvento() + " por Memorando");
    }
}
