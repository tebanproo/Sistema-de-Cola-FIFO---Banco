package vista;

import controlador.ColaBanco;
import modelo.Cliente;

import java.time.LocalTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ColaBanco banco = new ColaBanco();
        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE COLA DEL BANCO ===");
            System.out.println("1. Agregar cliente (tomar turno)");
            System.out.println("2. Atender siguiente cliente");
            System.out.println("3. Ver próximo cliente en espera");
            System.out.println("4. Mostrar todos los clientes en cola");
            System.out.println("5. Consultar cantidad de clientes en espera");
            System.out.println("6. Vaciar la cola");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    try {
                        System.out.print("Ingrese nombre: ");
                        String nombre = sc.nextLine();

                        System.out.print("Ingrese identificación: ");
                        String id = sc.nextLine();

                        System.out.print("Ingrese tipo de transacción (Depósito/Retiro/Consulta/Pago): ");
                        String tipo = sc.nextLine();

                        System.out.print("Hora de llegada (HH:MM): ");
                        String horaTexto = sc.nextLine();
                        LocalTime hora = LocalTime.parse(horaTexto);

                        Cliente cliente = new Cliente(nombre, id, tipo, hora);
                        banco.agregarCliente(cliente);

                        System.out.println("Cliente agregado a la cola.");

                    } catch (Exception e) {
                        System.out.println("Error: Datos inválidos.");
                    }
                    break;

                case 2:
                    Cliente atendido = banco.atenderCliente();
                    if (atendido == null) {
                        System.out.println("Error: No hay clientes en espera.");
                    } else {
                        System.out.println("Atendiendo a: " + atendido);
                    }
                    break;

                case 3:
                    Cliente siguiente = banco.verSiguiente();
                    if (siguiente == null) {
                        System.out.println("No hay clientes en espera.");
                    } else {
                        System.out.println("Próximo cliente: " + siguiente);
                    }
                    break;

                case 4:
                    banco.mostrarCola();
                    break;

                case 5:
                    System.out.println("Clientes en espera: " + banco.tamaño());
                    break;

                case 6:
                    banco.vaciarCola();
                    System.out.println("Cola vaciada.");
                    break;

                case 7:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 7);

        sc.close();
    }
}