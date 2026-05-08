package uce.edu.pa2.api.videojuego;

public class JuegoRol {

    private String nombre;
    private double precio;

    public JuegoRol(){

    }
    
    public JuegoRol(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    
}
