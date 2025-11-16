package service;

@lombok.ToString
public abstract class Duck {

    protected FlyBehavior flyBehavior;

    public abstract void display();

    public void swim() {System.out.println("Pueda nadar, incluso flotar");}

    public void quack(){ System.out.println("Quack QUACK!!"); }

    public void performFly(){ flyBehavior.fly();}

    public interface soundBehavior { void makeSound(); }

}
