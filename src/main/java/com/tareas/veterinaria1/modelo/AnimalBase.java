package com.tareas.veterinaria1.modelo;

public abstract class AnimalBase implements Animal{

    protected String nombre;
    protected int edad;

    public AnimalBase(String nombre,int edad){
        this.nombre = nombre;
        this.edad = edad;
    }

    @Override
    public int getEdad() {
        return this.edad;
    }

    public void setEdad(int edad){
        this.edad = edad;
    }

    @Override
    public String getNombre(){
        return this.nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    @Override
    public abstract void hacerSonido();

    @Override
    public abstract void mover();

    public void dormir(){
        System.out.println("Esta durmiendo");
    }

    @Override
    public String toString(){
        return String.format("nombre='%s', edad=%d", nombre, edad);
    }
}
