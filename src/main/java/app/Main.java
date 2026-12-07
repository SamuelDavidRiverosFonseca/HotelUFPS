package app;

import controlador.ControladorHotel;
import modelo.Hotel;
import vista.VentanaHotel;

public class Main {
    public static void main(String[] args) {
        Hotel modelo = new Hotel();
        VentanaHotel vista = new VentanaHotel();
        ControladorHotel controlador = new ControladorHotel(modelo, vista);
        controlador.iniciar();
    }
}
