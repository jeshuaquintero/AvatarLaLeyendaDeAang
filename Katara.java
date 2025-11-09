package org.example.avatarleyenda.Personajes;

import org.example.avatarleyenda.lasinterfaces.IMaestroAgua;

/**
 * Katara es un Maestro de Agua: extiende MaestroUnElemento e implementa IMaestroAgua.
 */
public class Katara extends MaestroUnElemento implements IMaestroAgua {

    public Katara(String nombre, String nacion, String estadoAnimo) {
        super(nombre, nacion, estadoAnimo);
    }

    @Override
    public void atacar() {
        System.out.println(getNombre() + " ataca con un látigo de agua.");
    }

    @Override
    public void controlarAgua() {
        System.out.println(getNombre() + " controla el agua elegantemente.");
    }

    @Override
    public void presentarse() {
        System.out.println("Soy " + getNombre() + ", Maestra Agua de la Tribu del Sur.");
    }
}
