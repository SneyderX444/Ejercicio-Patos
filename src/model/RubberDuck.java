package model;

import model.behavior.FlyNoWay;
import model.behavior.Squeak;

public class RubberDuck extends Duck {

    public RubberDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new Squeak();
    }

    @Override
    public void display() {
        System.out.println("Soy un Rubber Duck (pato de goma amarillo).");
    }
}
