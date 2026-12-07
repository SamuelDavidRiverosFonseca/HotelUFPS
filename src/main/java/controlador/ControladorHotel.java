package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Hotel;
import vista.VentanaHotel;

public class ControladorHotel implements ActionListener {

    private Hotel modelo;
    private VentanaHotel vista;

    public ControladorHotel(Hotel modelo, VentanaHotel vista) {
        this.modelo = modelo;
        this.vista = vista;
        this.vista.agregarOyente(this);
    }

    public void iniciar() {
        vista.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "REGISTRAR_HABITACION":
                vista.mostrar(modelo.registrarHabitacion(vista.getNumero(), vista.getTipo(), leerEntero(vista.getCapacidad()), leerDecimal(vista.getPrecio())));
                break;
            case "VER_ESTADO":
                vista.mostrar(modelo.verEstado());
                break;
            case "RESERVAR":
                vista.mostrar(modelo.reservar(vista.getDocumento(), vista.getNombre(), leerEntero(vista.getPersonas()), leerEntero(vista.getNoches()), vista.getTipoReserva()));
                break;
            case "REPORTAR_DANO":
                vista.mostrar(modelo.reportarDano(vista.getNumeroDano()));
                break;
        }
    }

    private int leerEntero(String texto) {
        if (texto.isEmpty()) return -1;
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) return -1;
        }
        return texto.length() > 9 ? -1 : Integer.parseInt(texto);
    }

    private double leerDecimal(String texto) {
        if (texto.isEmpty()) return -1;
        int puntos = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == '.') puntos++;
            else if (!Character.isDigit(c)) return -1;
        }
        if (puntos > 1 || texto.equals(".")) return -1;
        return Double.parseDouble(texto);
    }
}
