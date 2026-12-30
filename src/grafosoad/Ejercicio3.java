package grafosoad;

public class Ejercicio3 {

    public static void main(String[] args) {
        Grafo grafo = new Grafo(7);

        grafo.agregarArista(0, 1);
        grafo.agregarArista(0, 2);
        grafo.agregarArista(0, 3);
        grafo.agregarArista(0, 4);
        grafo.agregarArista(0, 5);
        grafo.agregarArista(6, 1);
        grafo.agregarArista(6, 2);
        grafo.agregarArista(6, 3);
        grafo.agregarArista(6, 4);
        grafo.agregarArista(6, 5);

        System.out.println("Ejercicio 3: dos nodos centrales");
        grafo.mostrarMatriz();
        grafo.mostrarGrados();
    }
}
