package com.example;

public class CotxeCombustio extends Cotxe {
    private int capacitatDiposit;

    public CotxeCombustio(String matricula, String marca, int places, double velocitatMaxima, int capacitatDiposit) {
        super(matricula, marca, places, velocitatMaxima);
        this.capacitatDiposit = capacitatDiposit;
    }

    @Override // Sobreescribe los valores de la variable
    public double calcularPreuLloguer(int dies) {
        return dies;
    }

}
