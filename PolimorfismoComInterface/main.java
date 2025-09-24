package PolimorfismoComInterface;

import java.util.ArrayList;
import java.util.List;

public class main {
    public static void main(String[] args) {
        List<IMeioTransporte> meioTransportes = new ArrayList<>();

        Bicicleta bicicleta = new Bicicleta();
        meioTransportes.add(bicicleta);

        Carro carro = new Carro();
        meioTransportes.add(carro);

        Trem trem = new Trem();
        meioTransportes.add(trem);

        for (int i = 0; i < meioTransportes.size(); i++) {
            meioTransportes.get(i).acelerar();
            System.out.println("===========================");
            meioTransportes.get(i).acelerar();
            System.out.println("===========================");
            meioTransportes.get(i).acelerar();
            System.out.println("===========================");
            meioTransportes.get(i).acelerar();
            System.out.println("===========================");
            meioTransportes.get(i).acelerar();
            System.out.println("===========================");
            meioTransportes.get(i).acelerar();
            System.out.println("===========================");
            meioTransportes.get(i).acelerar();
            System.out.println("===========================");
            meioTransportes.get(i).frear();
            System.out.println("===========================");
            meioTransportes.get(i).frear();
            System.out.println("===========================");
        }
    }
}
