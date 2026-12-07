package modelo;

import java.util.ArrayList;

public class Habitacion {
    private  String numero;
    private String tipo;
    private int capacidad;
    private double precio;
    private String estado;
    private ArrayList<Reserva> reserva;

    public Habitacion(String numero, String tipo, int capacidad, double precio) {
        this.numero = numero;
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.precio = precio;
        this.estado = "DISPONIBLE";
        this.reserva= new ArrayList<>();
    }

    public String getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public double getPrecio() {
        return precio;
    }

    public String getEstado() {
        return estado;
    }

    public ArrayList<Reserva> getReserva() {
        return reserva;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    @Override
    public String toString(){
        return numero+" | "+tipo+" | Capacidad: "+capacidad+" | "+estado+" | $"+precio+"\n"+reserva;
    }
    
}
