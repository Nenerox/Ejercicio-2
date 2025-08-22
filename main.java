import java.util.Scanner;

public class main {
    public static void main(String[] args) {
    int opcion = 0;
    int e = 0; // contador para eventos
    Scanner teclado = new Scanner(System.in);
    controlador controlador = new controlador();

    System.out.println("Bienvenido al sistema de gestión de eventos y salones.");

    while (opcion != 4) {
        System.out.println("Seleccione una opción:");
        System.out.println("1. Crear Salones disponibles");
        System.out.println("2. Crear evento");
        System.out.println("3. Asingnar salón a evento");
        System.out.println("4. Salir");
        
        opcion = teclado.nextInt();
        teclado.nextLine(); // Limpiar el buffer

        switch (opcion) {
            case 1:
                for (int s = 0; s < 4; s++) {
                System.out.println("Ingrese los datos del salón:");
                System.out.println("Ingrese el tamaño del salón (Grande, Mediano, Pequeño)");
                System.out.println("Ingrese la capacidad del salón");
                controlador.crearSalones(s);
                System.out.println("Salón creado exitosamente.");
                }
                break;
            case 2:
                if (e >= 10) {
                    System.out.println("No se pueden crear más eventos.");
                } else {
                System.out.println("Ingrese los datos del evento:");
                System.out.println("Ingrese el nombre del organizador");
                System.out.println("Ingrese el nombre del evento");
                System.out.println("Ingrese el tipo del evento (VIP, Regular)");
                System.out.println("Ingrese la fecha del evento (DD/MM/AAAA)");
                System.out.println("Ingrese la cantida de personas que asistiran");
                controlador.crearEvento(e);
                System.out.println("Evento creado exitosamente.");
                e++;
                }
                break;
            case 3:
                if (controlador.salones.length == 0 || controlador.eventos.length == 0) {
                    System.out.println("No hay salones o eventos disponibles para asignar.");
                } else {
                    int eventoSeleccionado = -1;
                    System.out.println("Desea asignar un evento de la lista de espera? (Si/No)");
                    String respuesta = teclado.nextLine();

                    if (respuesta.equalsIgnoreCase("Si") && controlador.eventosEspera[0] != null) {
                        System.out.println("Eventos en lista de espera:");
                        controlador.getEventosEspera();
                        System.out.println("Seleccione el número del evento que desea asignar:");
                        eventoSeleccionado = teclado.nextInt() - 1;
                        teclado.nextLine();
                    } else {
                        respuesta = "no";
                        System.out.println("Eventos disponibles:");
                        controlador.getEventos();
                        System.out.println("Seleccione el número del evento que desea asignar:");
                        eventoSeleccionado = teclado.nextInt() - 1;
                        teclado.nextLine(); 
                    }

                    System.out.println("Salones disponibles:");
                    if (respuesta.equalsIgnoreCase("no")) {System.out.println("0. Enviar a lista de espera");}
                    controlador.getSalones();
                    System.out.println("Seleccione el número del salón que desea asignar al evento o enviar a lista de espera:");
                    int salonSeleccionado = teclado.nextInt() - 1;
                    teclado.nextLine();

                    if (salonSeleccionado < 0) {
                        controlador.enviarAEspera(controlador.eventos[eventoSeleccionado]);
                        controlador.eventos[eventoSeleccionado] = null;
                        System.out.println("El evento ha sido enviado a la lista de espera.");
                    } else {
                    switch (controlador.reservarSalon(salonSeleccionado, eventoSeleccionado)) {
                        case 1:
                            System.out.println("El salón no tiene suficiente capacidad para el evento.");
                            break;
                        case 2:
                            System.out.println("El salón VIP solo puede ser reservado para eventos VIP.");
                            break;
                        case 3:
                            System.out.println("El salón ya está reservado.");
                            break;
                        case 4:
                        System.out.println("El salón ha sido reservado para el evento");
                            break;
                        default:
                            System.out.println("Selección inválida.");
                            break;
                        }                
                    } 
                }
                break;
            case 4:
                System.out.println("Saliendo del sistema");
                break;
            default:
                System.out.println("Opción no válida, por favor intente de nuevo.");
            }
        }
    }
}