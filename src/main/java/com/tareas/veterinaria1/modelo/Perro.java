package com.tareas.veterinaria1.modelo;

public class Perro extends AnimalBase{

    private int id;
    private String raza;

    //Constructor sin id (para crear nuevos perros)
    public Perro(String nombre,int edad,String raza){
        super(nombre,edad);
        this.raza = raza;
        this.id = -1;//Valor temporal , indica que aún no está en la BD
    }

    //Constructor con id (para perros ya existentes)
    public Perro(int id,String nombre,int edad,String raza){
        super(nombre,edad);
        this.id = id;
        this.raza = raza;
    }

    public int getId(){
        return this.id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getRaza(){
        return this.raza;
    }

    public void setRaza(String raza){
        this.raza = raza;
    }

    @Override
    public void hacerSonido(){
        System.out.println(nombre+" dice: Guau guau");
    }

    @Override
    public void mover(){
        System.out.println(nombre + " está corriendo feliz");
    }

    public void moverCola(){
        System.out.println(nombre + " está moviendo la cola");
    }

    @Override
    public String toString(){
        return String.format("Perro {nombre='%s', edad=%d, raza='%s'}", getNombre(), getEdad(), getRaza());
    }
}
