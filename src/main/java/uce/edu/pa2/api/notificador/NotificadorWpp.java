package uce.edu.pa2.api.notificador;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class NotificadorWpp implements Notificador {

    @Override
    public void enviar(String destino, String mensaje) {
        System.out.println("Enviando mensaje por WhatsApp: " + mensaje);

    }

}
