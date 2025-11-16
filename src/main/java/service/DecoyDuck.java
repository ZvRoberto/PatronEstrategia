package service;

import lombok.ToString;

@ToString
public class DecoyDuck extends Duck {

    public DecoyDuck() {
        flyBehavior = new FlyNoWay();
        MuteSound SoundBehavior = new MuteSound();
    }

    @Override
    public void display() {
        System.out.println("Soy un pato Decoy");
    }
}
