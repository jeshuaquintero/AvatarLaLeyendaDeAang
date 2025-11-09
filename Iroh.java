package org.example.avatarleyenda.Personajes;

import org.example.avatarleyenda.lasinterfaces.IMaestroFuego;
import org.example.avatarleyenda.lasinterfaces.ISabio;

public class Iroh extends MaestroUnElemento implements IMaestroFuego, ISabio {

    public Iroh(String nombre, String nacion, String estadoAnimo) {
        super("Iroh","Fuego","Sabio");
    }

    @Override
    public void controlarFuego() {
        System.out.println(getNombre() + " controla el fuego con serenidad y sabiduría.");
    }

    @Override
    public void atacar() {
        System.out.println(getNombre() + " realiza un ataque elegante de fuego.");
    }

    @Override
    public void darConsejoFilosofico() {
        System.out.println(getNombre() + ": \"Un té caliente puede cambiar el peor día.\"");
    }

    @Override
    public void presentarse() {
        System.out.println("Soy Iroh, amo del fuego... y del buen té.");
    }
}
