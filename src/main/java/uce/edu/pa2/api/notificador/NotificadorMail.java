package uce.edu.pa2.api.notificador;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class NotificadorMail implements Notificador {

    @Override
    public void enviar(String destino, String mensaje) {
        System.out.println("Se envia el mail al correo " + destino);
        System.out.println("Con el mensaje: " + mensaje);
    }

}