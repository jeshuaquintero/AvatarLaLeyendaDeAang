package org.example.avatarleyenda.Personajes;

import org.example.avatarleyenda.lasinterfaces.IEstratega;

public class Sokka extends Personaje implements IEstratega {

    private boolean tengoBoomeran;

    public Sokka(){
        super("Sokka","Agua","Feliz");
    }

    public void setTengoBoomeran(boolean tengoBoomeran){
        this.tengoBoomeran = tengoBoomeran;
    }
    public boolean getTengoBoomeran(){
        return this.tengoBoomeran;
    }

    @Override
    public void planearBatalla() {
        System.out.println(getNombre() + " planea una estrategia de batalla inteligente usando el entorno.");
    }

    @Override
    public void presentarse() {
        System.out.println("Soy Sokka, guerrero estratega de la Tribu Agua del Sur.");
    }

    @Override
    public String toString(){
        return "Yo soy "+ nombre +" "+ nacion +" "+ estadoAnimo;
    }
}
