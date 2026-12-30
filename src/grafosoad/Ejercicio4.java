package grafosoad;

import java.util.Scanner;

public class Ejercicio4 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numVertices = 0;

        // Se necesitan 6 vertices o mas para que un nodo tenga grado 5
        while (numVertices < 6) {
            System.out.print("Ingrese el numero de vertices (minimo 6): ");
            if (teclado.hasNextInt()) {
                numVertices = teclado.nextInt();
            } else {
                teclado.next(); // descarta lo que no sea un numero
            }
        }

        Grafo grafo = new Grafo(numVertices);

        // El nodo 0 se une con los nodos del 1 al 5
        for (int i = 1; i <= 5; i++) {
            grafo.agregarArista(0, i);
        }
        // Los demas quedan unidos en fila: 1-2, 2-3, 3-4...
        for (int i = 1; i < numVertices - 1; i++) {
            grafo.agregarArista(i, i + 1);
        }

        System.out.println("Ejercicio 4: nodo central y camino");
        grafo.mostrarMatriz();
        grafo.mostrarGrados();
    }
}
