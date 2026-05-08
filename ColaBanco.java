package controlador;

import modelo.Cliente;
import java.util.LinkedList;
import java.util.Queue;

public class ColaBanco {

    private Queue<Cliente> cola = new LinkedList<>();

    public void agregarCliente(Cliente cliente) {
        cola.offer(cliente);
    }

    public Cliente atenderCliente() {
        return cola.poll();
    }

    public Cliente verSiguiente() {
        return cola.peek();
    }

    public int tamaño() {
        return cola.size();
    }

    public void vaciarCola() {
        cola.clear();
    }

    public void mostrarCola() {
        if (cola.isEmpty()) {
            System.out.println("No hay clientes en espera.");
        } else {
            System.out.println("Clientes en cola:");
            for (Cliente c : cola) {
                System.out.println(c);
            }
        }
    }
}