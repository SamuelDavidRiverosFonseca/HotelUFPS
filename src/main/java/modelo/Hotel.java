package modelo;

import java.util.ArrayList;

public class Hotel {

    private ArrayList<Habitacion> listaHabitaciones;
    private int contadorReservas;
    private final String[] TIPOS = {"SENCILLA", "DOBLE", "SUITE"};

    public Hotel(){
        this.listaHabitaciones = new ArrayList<>();
        this.contadorReservas = 1;
    }

    //Metodos Auxiliares

    private Habitacion buscarHabitacion(String numero){
        for(Habitacion h:listaHabitaciones){
            if(h.getNumero().equalsIgnoreCase(numero)){
                return h;
            }
        }
        return null;
    }

    private int categoria(String tipo){
        for(int i=0; i<TIPOS.length; i++){
            if(TIPOS[i].equalsIgnoreCase(tipo)){
                return i;
            }
        }
        return -1;
    }

    private boolean esVigente(Reserva r){
        return r.getEstado().equals("ACTIVA") || r.getEstado().equals("REASIGNADA");
    }

    private Reserva buscarVigentePorDocumento(String documento){
        for(Habitacion h : listaHabitaciones){
            for(Reserva r : h.getReserva()){
                if(r.getDocumento().equalsIgnoreCase(documento) && esVigente(r)){
                    return r;
                }
            }
        }
        return null;
    }

    private Reserva buscarVigenteDeHabitacion(Habitacion h){
        for(Reserva r : h.getReserva()){
            if(esVigente(r)){
                return r;
            }
        }
        return null;
    }

    private Habitacion mejorHabitacion(String tipo, int personas){
        Habitacion mejor = null;
        for(Habitacion h : listaHabitaciones){
            if(h.getEstado().equals("DISPONIBLE")
               && h.getTipo().equalsIgnoreCase(tipo)
               && h.getCapacidad()>=personas){
                if(mejor==null || h.getPrecio()<mejor.getPrecio()){
                    mejor = h;
                }
            }
        }
        return mejor;
    }

    // RF1. registrar habitacion
    public String registrarHabitacion(String numero, String tipo, int capacidad, double precioNoche) {
        if(numero.isBlank()){
            return "ERROR: Ingrese un numero";
        }
        if(categoria(tipo)==-1){
            return "ERROR: El tipo debe ser SENCILLA, DOBLE o SUITE";
        }

        Habitacion h = buscarHabitacion(numero);

        if(h!=null){
            return "ERROR: Esta habitacion ya existe";
        }
        if(capacidad==-1){
            return "ERROR: Ingrese una capacidad valida";
        }
        if(capacidad<1){
            return "ERROR: La capacidad minima es de uno";
        }
        if (capacidad>6){
            return "ERROR: La capacidad maxima es de seis";
        }
        if(precioNoche==-1){
            return "ERROR: Ingrese un precio por noche valido";
        }
        if(precioNoche<=0){
            return "ERROR: El precio debe ser mayor que cero";
        }

        Habitacion nuevaHabitacion = new Habitacion(numero,tipo.toUpperCase(),capacidad,precioNoche);
        listaHabitaciones.add(nuevaHabitacion);
        return "HABITACION REGISTRADA:\n"+numero+" | "+tipo.toUpperCase()+" | Capacidad: "+capacidad+" | $"+precioNoche;
    }

    // RF1. ver estado
    public String verEstado() {
        if(listaHabitaciones.isEmpty()){
            return "ERROR: Primero cree alguna habitacion";
        }
        String str="LISTA DE HABITACIONES:\n";
        for(Habitacion h:listaHabitaciones){
            str+=h+"\n";
        }
        return str;
    }

    // RF2. Reservar
    public String reservar(String documento, String nombre, int personas, int noches, String tipo) {
        if(documento.isBlank()){
            return "ERROR: Ingrese un documento";
        }
        if(nombre.isBlank()){
            return "ERROR: Ingrese un nombre";
        }
        if(personas==-1 || personas<1){
            return "ERROR: Las personas deben ser 1 o mas";
        }
        if(noches==-1 || noches<1 || noches>30){
            return "ERROR: Las noches deben estar entre 1 y 30";
        }
        if(categoria(tipo)==-1){
            return "ERROR: El tipo debe ser SENCILLA, DOBLE o SUITE";
        }
        if(buscarVigentePorDocumento(documento)!=null){
            return "ERROR: El documento "+documento+" ya tiene una reserva vigente";
        }

        Habitacion h = mejorHabitacion(tipo, personas);
        if(h==null){
            return "ERROR: No hay habitacion "+tipo.toUpperCase()+" disponible para "+personas+" personas";
        }

        double total = h.getPrecio()*noches;
        Reserva r = new Reserva(contadorReservas, documento, nombre, personas, noches, h, total, "ACTIVA");
        contadorReservas++;
        h.getReserva().add(r);
        h.setEstado("OCUPADA");

        return "RESERVA CREADA:\n"+r;
    }

    // RF3. Reportar dano
    public String reportarDano(String numero) {
        if(numero.isBlank()){
            return "ERROR: Ingrese un numero de habitacion";
        }

        Habitacion h = buscarHabitacion(numero);
        if(h==null){
            return "ERROR: La habitacion "+numero+" no existe";
        }
        if(h.getEstado().equals("MANTENIMIENTO")){
            return "ERROR: La habitacion "+numero+" ya esta en mantenimiento";
        }

        if(h.getEstado().equals("DISPONIBLE")){
            h.setEstado("MANTENIMIENTO");
            return "HABITACION "+numero+" EN MANTENIMIENTO (estaba libre, no hay reservas afectadas)";
        }

        
        Reserva r = buscarVigenteDeHabitacion(h);
        h.setEstado("MANTENIMIENTO");

        Habitacion nueva = null;
        for(int i=categoria(h.getTipo()); i<TIPOS.length && nueva==null; i++){
            nueva = mejorHabitacion(TIPOS[i], r.getPersonas());
        }

        if(nueva==null){
            r.setEstado("CANCELADA");
            return "RESERVA CANCELADA:\n"+r+"\nNo hubo habitacion para reasignar. Valor a devolver: $"+r.getTotal();
        }

        h.getReserva().remove(r);
        nueva.getReserva().add(r);
        r.setHabitacion(nueva);
        r.setEstado("REASIGNADA");
        nueva.setEstado("OCUPADA");

        return "RESERVA REASIGNADA:\n"+r+"\nDe la habitacion "+h.getNumero()+" a la "+nueva.getNumero()
               +" ("+nueva.getTipo()+"). El total no cambia: $"+r.getTotal();
    }
}