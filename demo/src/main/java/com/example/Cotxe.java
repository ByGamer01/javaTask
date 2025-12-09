package com.example;

abstract class Cotxe extends Vehicle {
    
    // Atributs

    protected int places;
    protected double velocitatMaxima;

    public Cotxe(String matricula, String marca, int places, double velocitatMaxima) { // Le pasas el constructor(parametro) del padre
        super(matricula, marca); // llama al constructor de padre, y sus parametros(valores) para que su hijo pueda utilizarlos
        this.places = places; // atributos propios de coche pasados de fuera a dentro para poder utilizarlos
        this.velocitatMaxima = velocitatMaxima;
    }
    public double getVelocidadMaxima() {
        return velocitatMaxima;
    }


}
