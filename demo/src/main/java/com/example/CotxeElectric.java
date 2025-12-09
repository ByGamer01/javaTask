package com.example;

public class CotxeElectric extends Cotxe implements Recarregable{
    private int bateria;
    private double preu;

    public CotxeElectric(String matricula, String marca, int plaçes, double velocitatMaxima, int bateria, double preu) {
        super(matricula, marca,plaçes, velocitatMaxima);
        this.bateria = bateria;
        this.preu = preu;

    }

    public double calcularPreuLloguer(int dies) {
        return this.preu;
    }
    public int getNivellBateria() {
        return this.bateria;
    }

    public void carregarBateria() {
        this.bateria = 100;
    }






}
