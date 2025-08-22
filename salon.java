
import java.util.Scanner;

public class salon {
    Scanner teclado = new Scanner(System.in);
    private String tamaño;
    private int capacidad;
    private boolean VIP = false; 
    private boolean reservado = false;
    private evento eventoAsignado;

    public String getDatos() {
        return "Tamaño: " + tamaño + ", Capacidad: " + capacidad + ", Exlusivo VIP: " + (VIP ? "Si" : "No") + ", Reservado: " + reservado + (reservado ? ", Evento asignado: " + eventoAsignado.getDatos() : "");
    }

    public void Crear_salon() {
        this.tamaño = teclado.nextLine();
        this.capacidad = teclado.nextInt();
    }
    public void setVIP() {
        if (tamaño.equalsIgnoreCase("Grande")) {
            this.VIP = true;
        }
    }

    public int getCapacidad() {
        return capacidad;
    }
    public boolean getVIP() {
        return VIP;
    }
    public boolean getReservado() {
        return reservado;
    }
    public void setReservado(boolean reservado) {
        this.reservado = reservado;
    }
    public void setEventoAsignado(evento eventoAsignado) {
        this.eventoAsignado = eventoAsignado;
    }
}