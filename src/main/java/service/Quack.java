package service;

import lombok.ToString;

@ToString
public class Quack implements SoundBehavior {

    @Override
    public void MakeSound() {
        System.out.println("Quack Quack!!");
    }
}
