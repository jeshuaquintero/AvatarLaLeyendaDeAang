package org.example.avatarleyenda.Personajes;

import org.example.avatarleyenda.lasinterfaces.IMaestroAgua;
import org.example.avatarleyenda.lasinterfaces.IMaestroAire;
import org.example.avatarleyenda.lasinterfaces.IMaestroFuego;
import org.example.avatarleyenda.lasinterfaces.IMaestroTierra;

/**
 * Aang (el Avatar) no es MaestroUnElemento en este diseño (es Avatar),
 * implementa las 4 interfaces de control de elemento.
 */
public class Aang extends Personaje implements IMaestroAire, IMaestroFuego, IMaestroTierra, IMaestroAgua {

    private boolean estadoAvatar;

    public Aang() {
        // mantenemos la construcción simple, acorde al estilo de Sokka/tu proyecto
        super("Aang", "Aire del Este", "Sereno");
        this.estadoAvatar = false;
    }

    @Override
    public void presentarse() {
        System.out.println("Soy Aang, el Avatar.");
    }

    @Override
    public void controlarAgua() {
        System.out.println(getNombre() + " controla agua.");
    }

    @Override
    public void controlarTierra() {
        System.out.println(getNombre() + " controla tierra.");
    }

    @Override
    public void controlarFuego() {
        System.out.println(getNombre() + " controla fuego.");
    }

    @Override
    public void controlarAire() {
        System.out.println(getNombre() + " controla aire.");
    }

    // Aang no extiende MaestroUnElemento aquí, por eso no tiene atacar() por diseño.
    public boolean isEstadoAvatar() {
        return estadoAvatar;
    }

    public void setEstadoAvatar(boolean estadoAvatar) {
        this.estadoAvatar = estadoAvatar;
    }
}
