package model;

import model.behavior.FlyNoWay;
import model.behavior.MuteQuack;

public class DecoyDuck extends Duck {

    public DecoyDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new MuteQuack();
    }

    @Override
    public void display() {
        System.out.println("Soy un Decoy Duck (pato decorativo de madera).");
    }
}
