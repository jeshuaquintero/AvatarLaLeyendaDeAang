package org.example.avatarleyenda;

import org.example.avatarleyenda.Personajes.*;
import org.example.avatarleyenda.lasinterfaces.*;

import java.util.ArrayList;

public class ReunionEquipoAvatar {

    public static void main(String[] args) {

        ArrayList<Personaje> equipo = new ArrayList<>();

        equipo.add(new Sokka());
        equipo.add(new Katara("Katara","Agua","Serena"));
        equipo.add(new Aang());
        equipo.add(new Toph("Toph","Tierra","Ruda"));
        equipo.add(new Zuko("Zuko","Fuego","Feliz"));
        equipo.add(new Iroh("Iroh","Fuego","Sabio"));

        System.out.println("========= REUNIÓN DEL EQUIPO AVATAR ==========");

        for(Personaje p : equipo){
            p.presentarse();

            if(p instanceof IMaestroAgua){
                ((IMaestroAgua)p).controlarAgua();
            }

            if(p instanceof IMaestroTierra){
                ((IMaestroTierra)p).controlarTierra();
            }

            if(p instanceof IMaestroFuego){
                ((IMaestroFuego)p).controlarFuego();
            }

            if(p instanceof IMaestroAire){
                ((IMaestroAire)p).controlarAire();
            }

            // cap. maestro un elemento → tienen atacar()
            if (p instanceof MaestroUnElemento) {
                ((MaestroUnElemento) p).atacar();
            }

            if(p instanceof IEstratega){
                ((IEstratega)p).planearBatalla();
            }

            if(p instanceof ISabio){
                ((ISabio)p).darConsejoFilosofico();
            }

            System.out.println("----------------------------------");
        }

        System.out.println("========= FIN REUNIÓN ==========");
    }
}


/*
================= REFLEXIÓN FINAL DEL MODELO POO =================

1) Polimorfismo:
Fue posible añadir personajes tan diferentes a la misma lista porque todos heredan de Personaje.
Aunque tengan poderes completamente distintos, todos comparten la misma base. Java permite que
objetos diferentes se traten como uno solo a nivel general mientras compartan el mismo padre.
Eso es polimorfismo.

2) instanceof y Casting:
Teníamos que usar instanceof porque la variable p era de tipo Personaje, y no todos los personajes
tienen los mismos métodos o poderes. Si llamara planearBatalla() sin preguntar primero, Java daría error
porque Personaje no define ese metodo. Primero pregunto si realmente ese personaje tiene ese rol,
y si sí, hago casting y entonces sí llamo su habilidad real.

3) Diseño de Iroh:
Iroh combina dos tipos: Maestro Fuego y Sabio. Esto muestra lo flexible que son las interfaces,
porque un personaje puede tener más de una habilidad o rol sin romper la herencia. Puede ser fuego + sabio
al mismo tiempo gracias a interfaces.

4) Maestro Lava (Bolin):
Un Maestro Lava es básicamente un Maestro Tierra con evolución especial. Por eso yo lo modelaría usando ambas cosas:
herencia (como Tierra para mantener base) y también una interfaz nueva para la habilidad de lava. Así no mezclo responsabilidades
y el mundo sigue pudiendo crecer sin desorden ni romper diseño.

===============================================================
*/
