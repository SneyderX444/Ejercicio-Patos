package model;

import model.behavior.FlyWithWings;
import model.behavior.Quack;

public class MallardDuck extends Duck {

    public MallardDuck() {
        flyBehavior = new FlyWithWings();
        quackBehavior = new Quack();
    }

    @Override
    public void display() {
        System.out.println("Soy un Mallard Duck (pato real de cuello verde).");
    }
}
