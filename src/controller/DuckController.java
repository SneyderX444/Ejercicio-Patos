package controller;

import model.Duck;
import model.behavior.FlyBehavior;
import model.behavior.QuackBehavior;
import view.DuckSimulatorView;

public class DuckController {

    private Duck duck;
    private DuckSimulatorView view;

    public DuckController(Duck duck) {
        this.duck = duck;
        this.view = new DuckSimulatorView();
    }

    public void mostrarInformacion() {
        duck.display();
        duck.swim();
        duck.performFly();
        duck.performQuack();
    }

    public void cambiarComportamientoVuelo(FlyBehavior nuevoComportamiento) {
        duck.setFlyBehavior(nuevoComportamiento);
        view.mostrarMensaje("Comportamiento de vuelo actualizado.");
    }

    public void cambiarComportamientoSonido(QuackBehavior nuevoComportamiento) {
        duck.setQuackBehavior(nuevoComportamiento);
        view.mostrarMensaje("Comportamiento de sonido actualizado.");
    }

    public Duck getDuck() {
        return duck;
    }
}
