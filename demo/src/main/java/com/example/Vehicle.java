package com.example;

abstract class Vehicle {
    protected String matricula;
    protected String marca;

    public Vehicle(String matricula, String marca) {
        this.matricula = matricula;
        this.marca = marca;
    }

    public abstract double calcularPreuLloguer(int dies); // double es el identificador del metodo abstracto

    public void mostrarInfo() {
        System.out.println("--- FITXA VEHICLE ---");
        System.out.println("Marca: " + marca);
        System.out.println("Matrícula: " + matricula);
    }

}
