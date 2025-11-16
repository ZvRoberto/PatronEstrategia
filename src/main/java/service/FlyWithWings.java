package service;


@lombok.ToString
public class FlyWithWings implements FlyBehavior {
    public FlyWithWings() {
    }

    @Override
    public void fly() {
        System.out.println("Puedo volar...");
    }
}
