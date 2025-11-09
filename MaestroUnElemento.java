package org.example.avatarleyenda.Personajes;

/**
 * Clase abstracta para personajes que son maestros de UN elemento.
 * Define atacar() como abstracto, que las subclases deben implementar.
 */
public abstract class MaestroUnElemento extends Personaje {

    public MaestroUnElemento(String nombre, String nacion, String estadoAnimo) {
        super(nombre, nacion, estadoAnimo);
    }

    public abstract void atacar();
}