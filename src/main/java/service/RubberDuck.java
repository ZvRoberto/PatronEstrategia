package service;

@lombok.ToString
public class RubberDuck extends Duck{
    public RubberDuck() {
        
        flyBehavior = new FlyNoWay();
        Squeak soundBehavior = new Squeak();
    }
    @Override
    public void display() {
        System.out.println("Squeak!! Squeak!!");
    }
}
