package PolimorfismoComInterface;

public class Carro implements IMeioTransporte{
    int velocidade = 0;

    @Override
    public void acelerar() {
        if (velocidade <= 180){
            velocidade += 10;
            System.out.println("O carro acelerou!" + velocidade + "km/h. Coloquem os cintos de segurança.");
        } else {
            throw new IllegalStateException("Já atingiu o limite máximo de velocidade");
        }
    }

    @Override
    public void frear() {
        if (velocidade > 0) {
            velocidade -= 10;
            System.out.println("O carro freiou, estamos a " + velocidade + " km/h.");
        } else {
            throw new IllegalStateException("Estamos parados! " + velocidade + " km/h.");
        }

    }
}
