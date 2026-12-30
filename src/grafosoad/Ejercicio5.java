package grafosoad;

import java.util.Scanner;

public class Ejercicio5 {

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

        // Ciclo: cada nodo con el siguiente y el ultimo con el primero
        for (int i = 0; i < numVertices; i++) {
            grafo.agregarArista(i, (i + 1) % numVertices);
        }
        // Tres arcos mas para que el nodo 0 llegue a grado 5
        for (int i = 2; i <= 4; i++) {
            grafo.agregarArista(0, i);
        }

        System.out.println("Ejercicio 5: ciclo con nodo principal");
        grafo.mostrarMatriz();
        grafo.mostrarGrados();
    }
}
