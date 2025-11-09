package org.example.avatarleyenda.Personajes;

import org.example.avatarleyenda.lasinterfaces.IMaestroTierra;

public class Toph extends MaestroUnElemento implements IMaestroTierra {

    public Toph(String nombre, String nacion, String estadoAnimo) {
        super("Toph","Tierra","Ruda");
    }

    @Override
    public void controlarTierra() {
        System.out.println(getNombre() + " controla la tierra con maestría absoluta.");
    }

    @Override
    public void atacar() {
        System.out.println(getNombre() + " crea una onda sísmica devastadora.");
    }

    @Override
    public void presentarse() {
        System.out.println("Soy Toph, la maestra tierra más fuerte del mundo.");
    }
}
