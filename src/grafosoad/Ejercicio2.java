package grafosoad;

public class Ejercicio2 {

    public static void main(String[] args) {
        Grafo grafo = new Grafo(7);

        grafo.agregarArista(0, 1);
        grafo.agregarArista(1, 2);
        grafo.agregarArista(2, 3);
        grafo.agregarArista(3, 4);
        grafo.agregarArista(4, 5);
        grafo.agregarArista(5, 6);
        grafo.agregarArista(6, 0);
        grafo.agregarArista(0, 2);
        grafo.agregarArista(0, 3);
        grafo.agregarArista(0, 4);

        System.out.println("Ejercicio 2: ciclo con diagonales");
        grafo.mostrarMatriz();
        grafo.mostrarGrados();
    }
}
