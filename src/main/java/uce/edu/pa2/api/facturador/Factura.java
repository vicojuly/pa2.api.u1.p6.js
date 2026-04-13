package uce.edu.pa2.api.facturador;

public class Factura {

    private String nombre;
    private String apellido;
    private String cedula;
    private double total;

    public Factura() {
    }

    public Factura(String nombre, String apellido, String cedula, double total) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.total = total;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public String getCedula() {
        return cedula;
    }
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }
    public double getTotal() {
        return total;
    }   
    public void setTotal(double total) {
        this.total = total;
    }

    
}
