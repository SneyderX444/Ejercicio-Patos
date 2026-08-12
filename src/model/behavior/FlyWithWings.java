package model.behavior;

public class FlyWithWings implements FlyBehavior {

    @Override
    public void fly() {
        System.out.println("Estoy volando con mis alas!");
    }
}
