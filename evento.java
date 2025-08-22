import java.util.Scanner;

public class evento {
    Scanner teclado = new Scanner(System.in);
    private String organizador;
    private String nombre;
    private String tipo;
    private String fecha;
    private int personas;

    public void crearEvento() {
        this.organizador = teclado.nextLine();
        this.nombre = teclado.nextLine();
        this.tipo = teclado.nextLine();
        this.fecha = teclado.nextLine();
        this.personas = teclado.nextInt();
    }

    public String getDatos() {
        return "Organizador: " + organizador + ", Nombre: " + nombre + ", Tipo: " + tipo + ", Fecha: " + fecha + ", Numero de personas: " + personas;
    }

    public String getOrganizador() {
        return organizador;
    }
    public String getTipo() {
        return tipo;
    }
    public int getPersonas() {
        return personas;
    }

}