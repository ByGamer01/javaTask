package com.example;

public class Main {
    public static void main(String[] args) {


        CotxeCombustio ct = new CotxeCombustio("0862NDR", "Honda", 8, 40.0, 50); // Cannot instantiate the type Cotxe es el error que me da

        ct.calcularPreuLloguer(50);

        CotxeElectric cte = new CotxeElectric("4566MMM", "yamaha", 8, 50.0, 60, 500.9);

        cte.calcularPreuLloguer(3);
        cte.carregarBateria();
        cte.getNivellBateria();
        cte.getVelocidadMaxima();

        Patinet pt = new Patinet("4567MMM", "Toyota", 100);

        pt.mostrarInfo();
        pt.carregarBateria();
        pt.getNivellBateria();
        pt.calcularPreuLloguer(80);
    }
}