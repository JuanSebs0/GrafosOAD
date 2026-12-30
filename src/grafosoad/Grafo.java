package grafosoad;

public class Grafo {
    private int[][] matrizAdyacencia;
    private int numVertices;

    // Constructor: crea la matriz llena de ceros
    public Grafo(int numVertices) {
        this.numVertices = numVertices;
        matrizAdyacencia = new int[numVertices][numVertices];
    }

    // Agrega un arco entre dos nodos (grafo no dirigido)
    public void agregarArista(int origen, int destino) {
        matrizAdyacencia[origen][destino] = 1;
        matrizAdyacencia[destino][origen] = 1;
    }

    // Muestra la matriz de adyacencia
    public void mostrarMatriz() {
        System.out.println("Matriz de Adyacencia:");
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                System.out.print(matrizAdyacencia[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Cuenta los vertices adyacentes a un nodo
    public int calcularGrado(int vertice) {
        int grado = 0;
        for (int j = 0; j < numVertices; j++) {
            grado += matrizAdyacencia[vertice][j];
        }
        return grado;
    }

    // Muestra el grado de cada nodo y el grado del grafo (el mayor)
    public void mostrarGrados() {
        int mayor = 0;
        int suma = 0;
        for (int i = 0; i < numVertices; i++) {
            int grado = calcularGrado(i);
            System.out.println("Nodo " + i + ": grado " + grado);
            suma += grado;
            if (grado > mayor) {
                mayor = grado;
            }
        }
        System.out.println("Grado del grafo: " + mayor);
        System.out.println("Numero de arcos: " + (suma / 2));
    }
}
