package uce.edu.pa2.api.notificador;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class NotificadorSelector {

    @Inject
    private NotificadorMail mail;

    @Inject
    private NotificadorSMS sms;

    @Inject
    private NotificadorWpp wpp;

    public Notificador seleccionar(double total) {
        if (total >= 100) {
            return mail;
            //menor a 50 se envia por wpp
        } if (total <50) {
            return wpp;
        }else {
            return sms;
        }

    }
}
