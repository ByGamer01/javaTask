package com.example;

public class Patinet extends Vehicle implements Recarregable {
    private int bateria;

    public Patinet(String matricula, String marca, int bateria) {
        super(matricula, marca);
        this.bateria = bateria;
    }

    public double calcularPreuLloguer(int dies) {
        return dies;
    }

    public int getNivellBateria() {
        return bateria;
    }

    public void carregarBateria() {
        System.out.println("cargando");
    }

    @Override
    public void mostrarInfo() {
        System.out.println("--- FITXA VEHICLE ---");
        System.out.println("Marca: " + marca);
        System.out.println("Matrícula: " + matricula);
    }

}
