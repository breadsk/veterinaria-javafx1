package com.tareas.veterinaria1.modelo;

public class PerroDomestico extends Perro implements Mascota{
    private String dueno;

    //String nombre,int edad,String raza
    public PerroDomestico(String nombre,int edad , String raza,String dueno){
        super(nombre,edad ,raza);
        this.dueno = dueno;
    }

    @Override
    public void jugar(){
        System.out.println(nombre + " está jugando con " + dueno);
    }

    @Override
    public void setDueno(String dueno){
        this.dueno = dueno;
    }

    @Override
    public String getDueno(){
        return dueno;
    }
}
