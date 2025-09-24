package PolimorfismoComInterface;

public class Bicicleta implements IMeioTransporte{
    int velocidade = 0;
    @Override
    public void acelerar(){
        if (velocidade < 40){
            velocidade += 2;
            System.out.println("A bici acelerou!" + velocidade + "km/h. Se segura!");
        } else {
            throw new IllegalStateException("Já atingiu o limite máximo de velocidade");
        }
    }

    @Override
    public void frear(){
        if (velocidade - 5 > 0) {
            velocidade -= 5;
            System.out.println("A bici freiou, estamos a " + velocidade + " km/h.");
        } else {
            throw new IllegalStateException("Não é possível freiar abaixo de 0 km/h");
        }

    }
}
