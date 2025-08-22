
public class controlador {
    public salon[] salones = new salon[4];
    public evento[] eventos = new evento[4];
    public evento[] eventosEspera = new evento[6];

    public void crearSalones(int s) {
            salon nuevoSalon = new salon();
            nuevoSalon.Crear_salon();
            nuevoSalon.setVIP();
            salones[s] = nuevoSalon;
    }
    public void crearEvento(int e) {
        evento nuevoEvento = new evento();
        nuevoEvento.crearEvento();
        eventos[e] = nuevoEvento;
    }

    public void getSalones() {
        for (int i = 0; i < salones.length; i++) {
            if (salones[i] != null) {
                System.out.println((i + 1) + ". " + salones[i].getDatos());
            }
        }
    }
    public void getEventos() {
        for (int i = 0; i < eventos.length; i++) {
            if (eventos[i] != null) {
                System.out.println((i + 1) + ". " + eventos[i].getDatos());
            }
        }
    }
    public void getEventosEspera() {
        for (int i = 0; i < eventosEspera.length; i++) {
            if (eventosEspera[i] != null) {
                System.out.println((i + 1) + ". " + eventosEspera[i].getDatos());
            }
        }
    }
    public void enviarAEspera(evento evento) {
        for (int i = 0; i < eventosEspera.length; i++) {
            if (eventosEspera[i] == null) {
                eventosEspera[i] = evento;
                break;
            }
        }
    }

    public int reservarSalon(int salonSeleccionado, int eventoSeleccionado) {
        if (salonSeleccionado < 0 || salonSeleccionado >= salones.length || eventoSeleccionado < 0 || eventoSeleccionado >= eventos.length) {
            return 0;
        }
        
        salon salonElegido = salones[salonSeleccionado];
        evento eventoElegido = eventos[eventoSeleccionado];

        if (salonElegido.getCapacidad() < eventoElegido.getPersonas()) {
            return 1;
        }
        else if (salonElegido.getVIP() && eventoElegido.getTipo().equalsIgnoreCase("VIP") == false) {
            return 2;
        }
        else if (salonElegido.getReservado()) {
            return 3;
        } else {
            salonElegido.setReservado(true);
            salonElegido.setEventoAsignado(eventoElegido);
            eventos[eventoSeleccionado] = null;
            return 4;
        }

    }
}