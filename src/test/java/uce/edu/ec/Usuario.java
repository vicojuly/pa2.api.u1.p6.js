package uce.edu.ec;

public class Usuario {

    private String nombre;
    private String identificador;

    public Usuario() {
    }
    public Usuario(String nombre, String identificador) {
        this.nombre = nombre;
        this.identificador = identificador;
    }   

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getIdentificador() {
        return identificador;
    }
    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    
}
