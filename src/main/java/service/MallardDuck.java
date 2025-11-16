package service;

public class MallardDuck extends Duck {

    public MallardDuck() {
        flyBehavior = new FlyWithWings();
        Quack soundBehavior = new Quack();
    }

    @Override
    public void display() {
        System.out.println("Hola, soy un pato Mallard quack");
    }

    @Override
    public void performFly() {
        flyBehavior.fly();
    }

    @Override
    public String toString() {
        return "MallardDuck{}";
    }
}
