package com.tareas.veterinaria1.modelo;

public class Gato extends AnimalBase{

    private int vidas;

    public Gato(String nombre,int edad,int vidas){
        super(nombre,edad);
        this.vidas = vidas;
    }

    public int getVidas(){
        return this.vidas;
    }

    public void setVidas(int vidas){
        this.vidas = vidas;
    }

    @Override
    public void hacerSonido(){
        System.out.println(nombre+" dice: Miau miau");
    }

    @Override
    public void mover(){
        System.out.println(nombre+" está arañando los sillones");
    }

    public void ronronear(){
        System.out.println(nombre + " está ronroneando ... grgrrrrrrrr");
    }

    @Override
    public String toString(){
        return "Gato {nombre:"+getNombre() + ",edad: " + getEdad() + ",vidas: "+ getVidas() + "}";
    }


}
