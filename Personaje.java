package org.example.avatarleyenda.Personajes;

/**
 * Clase base para todos los personajes.
 * Atributos protegidos para que las subclases (p.ej. Sokka) accedan directamente.
 */
public class Personaje {
    protected String nombre;
    protected String nacion;
    protected String estadoAnimo;

    public Personaje(String nombre, String nacion, String estadoAnimo) {
        this.nombre = nombre;
        this.nacion = nacion;
        this.estadoAnimo = estadoAnimo;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNacion() {
        return nacion;
    }
    public void setNacion(String nacion) {
        this.nacion = nacion;
    }

    public String getEstadoAnimo() {
        return estadoAnimo;
    }
    public void setEstadoAnimo(String estadoAnimo) {
        this.estadoAnimo = estadoAnimo;
    }

    /** Método estándar de presentación pedido por la tarea */
    public void presentarse(){
        System.out.println("Hola, soy " + nombre + " de la nacion " + nacion);
    }

    @Override
    public String toString() {
        return nombre + " : " + nacion + " (" + estadoAnimo + ")";
    }
}
