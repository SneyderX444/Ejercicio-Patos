package app;

import controller.DuckController;
import model.DecoyDuck;
import model.Duck;
import model.MallardDuck;
import model.RubberDuck;
import model.behavior.FlyRocketPowered;
import view.DuckSimulatorView;

public class Main {

    public static void main(String[] args) {

        DuckSimulatorView view = new DuckSimulatorView();

        view.mostrarTitulo("MallardDuck");
        Duck mallardDuck = new MallardDuck();
        DuckController mallardController = new DuckController(mallardDuck);
        mallardController.mostrarInformacion();

        view.mostrarTitulo("RubberDuck");
        Duck rubberDuck = new RubberDuck();
        DuckController rubberController = new DuckController(rubberDuck);
        rubberController.mostrarInformacion();

        view.mostrarTitulo("DecoyDuck");
        Duck decoyDuck = new DecoyDuck();
        DuckController decoyController = new DuckController(decoyDuck);
        decoyController.mostrarInformacion();

        view.mostrarTitulo("DecoyDuck con nuevo comportamiento (FlyRocketPowered)");
        view.mostrarSeparador();
        view.mostrarMensaje("Comportamiento original:");
        decoyDuck.performFly();

        decoyController.cambiarComportamientoVuelo(new FlyRocketPowered());

        view.mostrarMensaje("Comportamiento nuevo:");
        decoyDuck.performFly();
    }
}
