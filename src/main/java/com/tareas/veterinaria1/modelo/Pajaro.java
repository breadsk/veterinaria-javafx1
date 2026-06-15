package com.tareas.veterinaria1.modelo;

public class Pajaro extends AnimalBase{
    private String tipoAve;

    public Pajaro(String nombre, int edad,String tipoAve){
        super(nombre,edad);
        this.tipoAve = tipoAve;
    }

    public String getTipoAve(){
        return this.tipoAve;
    }

    public void setTipoAve(String tipoAve){
        this.tipoAve = tipoAve;
    }

    @Override
    public void hacerSonido(){
        System.out.println(getNombre() + " dice: !Pio Pio!");
    }

    @Override
    public void mover(){
        System.out.println(getNombre() + " está volando");
    }

    @Override
    public String toString() {
        return String.format("Pajaro{nombre='%s', edad=%d, tipoPico='%s'}",
                getNombre(), getEdad(), tipoAve);
    }
}

