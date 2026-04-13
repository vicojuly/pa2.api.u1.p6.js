package uce.edu.pa2.api.facturador;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class FacturaService {

    @Inject
    private NotificadorSMS notificadorSMS;
   
    public void registrar(Factura factura) {

        System.out.println("Registrando factura");
        System.out.println("Nombre: " + factura.getNombre());
        System.out.println("Apellido: " + factura.getApellido());
        System.out.println("Cedula: " + factura.getCedula());
        System.out.println("Total: " + factura.getTotal());
        System.out.println("Guardando en la base de datos");

        notificadorSMS.enviar("0999999999", "Se ha creado una factura");
    }

}
