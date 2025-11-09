package org.example.avatarleyenda;

import org.example.avatarleyenda.Personajes.*;

public class HelloApplication {

    public static void main(String[] args) {

        System.out.println("======= TEST GENERAL DE PERSONAJES =======");

        Sokka sokka = new Sokka();
        sokka.presentarse();
        sokka.planearBatalla();
        System.out.println(sokka);

        Katara katara = new Katara("Katara","Agua","Serena");
        katara.presentarse();
        katara.controlarAgua();
        katara.atacar();

        Aang aang = new Aang();
        aang.presentarse();
        aang.controlarAgua();
        aang.controlarTierra();
        aang.controlarFuego();
        aang.controlarAire();

        Toph toph = new Toph("Toph","Tierra","Ruda");
        toph.presentarse();
        toph.controlarTierra();
        toph.atacar();

        Zuko zuko = new Zuko("Zuko","Fuego","Feliz");
        zuko.presentarse();
        zuko.controlarFuego();
        zuko.atacar();

        Iroh iroh = new Iroh("Iroh","Fuego","Sabio");
        iroh.presentarse();
        iroh.controlarFuego();
        iroh.atacar();
        iroh.darConsejoFilosofico();

        System.out.println("======= FIN TEST =======");
        System.out.println("El main final para entrega será ReunionEquipoAvatar.java");
    }
}
