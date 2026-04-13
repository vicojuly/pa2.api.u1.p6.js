package uce.edu.pa2.api.facturador;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class NotificadorSMS {

    public void enviar(String numero, String mensaje) {
        System.out.println("Se envia el SMS al numero " + numero);
        System.out.println("Con el mensaje: " + mensaje);
    }

}
