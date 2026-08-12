package view;

public class DuckSimulatorView {

    public void mostrarTitulo(String titulo) {
        System.out.println();
        System.out.println("===== " + titulo + " =====");
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarSeparador() {
        System.out.println("-----------------------------------");
    }
}
