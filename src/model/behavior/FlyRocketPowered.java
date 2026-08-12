package model.behavior;

public class FlyRocketPowered implements FlyBehavior {

    @Override
    public void fly() {
        System.out.println("Estoy volando con propulsion de cohete!");
    }
}
