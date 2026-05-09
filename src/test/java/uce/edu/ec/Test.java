package uce.edu.ec;

public class Test {
    public static void main(String[] args) {

        AdminEventos adminEventos = new AdminEventos();

        System.out.println("Test de auditoría de eventos");
        System.out.println("Creando usuario y evento...");
      
        adminEventos.registrarEvento(new Usuario("Juan Perez", "0503976441"), new Evento("N"));
        adminEventos.registrarEvento(new Usuario("Julia Soto", "1705632188"), new Evento("C"));
    }

}
