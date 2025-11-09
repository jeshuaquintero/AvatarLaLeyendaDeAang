package org.example.avatarleyenda.Personajes;

import org.example.avatarleyenda.lasinterfaces.IMaestroFuego;

public class Zuko extends MaestroUnElemento implements IMaestroFuego {

    public Zuko(String nombre, String nacion, String estadoAnimo) {
        super("Zuko","Fuego","Feliz");
    }

    @Override
    public void controlarFuego() {
        System.out.println(getNombre() + " controla fuego con determinación y precisión.");
    }

    @Override
    public void atacar() {
        System.out.println(getNombre() + " lanza una ráfaga de fuego ardiente.");
    }

    @Override
    public void presentarse() {
        System.out.println("Soy Zuko, príncipe del fuego.");
    }
}
