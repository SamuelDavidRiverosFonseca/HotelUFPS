package modelo;

public class Reserva {
    private int consecutivo;
    private String documento;
    private String nombre;
    private int personas;
    private int noches;
    private Habitacion habitacion;
    private double total;
    private String estado;

    public Reserva(int consecutivo, String documento, String nombre, int personas, int noches, Habitacion habitacion, double total, String estado) {
        this.consecutivo = consecutivo;
        this.documento = documento;
        this.nombre = nombre;
        this.personas = personas;
        this.noches = noches;
        this.habitacion = habitacion;
        this.total = total;
        this.estado = estado;
    }

    public int getConsecutivo() { return consecutivo; }
    public String getDocumento() { return documento; }
    public String getNombre() { return nombre; }
    public int getPersonas() { return personas; }
    public int getNoches() { return noches; }
    public Habitacion getHabitacion() { return habitacion; }
    public double getTotal() { return total; }
    public String getEstado() { return estado; }

    public void setHabitacion(Habitacion habitacion) { this.habitacion = habitacion; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        
        return "Reserva #" + consecutivo + " | " + documento + " | " + nombre + " | " + personas
               + " personas | " + noches + " noches | Hab " + habitacion.getNumero()
               + " | $" + total + " | " + estado;
    }
}