package uce.edu.pa2.api.notificador;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class NotificadorSMS implements Notificador {

    @Override
    public void enviar(String numero, String mensaje) {
        System.out.println("Se envía un SMS al numero " + numero);
        System.out.println("Con el mensaje: " + mensaje);
    }

}
