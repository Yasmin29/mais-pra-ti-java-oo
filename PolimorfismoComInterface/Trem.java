package PolimorfismoComInterface;

public class Trem implements IMeioTransporte {
    int velocidade = 0;
    @Override
    public void acelerar(){
        if (velocidade < 300){
            velocidade += 20;
            System.out.println("O trem acelerou, estamos à " + velocidade + "km/h. Talvez você chege a tempo no trabalho.");
        } else {
            throw new IllegalStateException("Já atingiu o limite máximo de velocidade");
        }
    }

    public void frear(){
        if (velocidade > 0) {
            velocidade -= 10;
            System.out.println("O trem freou, talvez você se atrase. Estamos a " + velocidade + " km/h.");
        } else {
            throw new IllegalStateException("Estamos parados! " + velocidade + " km/h.");
        }
    }
}
