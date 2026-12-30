package grafosoad;

public class Ejercicio1 {

    public static void main(String[] args) {
        Grafo grafo = new Grafo(7);

        grafo.agregarArista(0, 1);
        grafo.agregarArista(0, 2);
        grafo.agregarArista(0, 3);
        grafo.agregarArista(0, 4);
        grafo.agregarArista(0, 5);
        grafo.agregarArista(5, 6);

        System.out.println("Ejercicio 1: estrella con un nodo extra");
        grafo.mostrarMatriz();
        grafo.mostrarGrados();
    }
}
