import java.util.ArrayList;

public class GrafoMatriz {

    private ArrayList<String> vertices = new ArrayList<>();
    private int[][] matriz;

    public GrafoMatriz(int tamañoMaximo) {
        matriz = new int[tamañoMaximo][tamañoMaximo];
    }

    public void agregarVertice(String v) {
        vertices.add(v);
    }

    public void agregarArista(String origen, String destino) {
        int i = vertices.indexOf(origen);
        int j = vertices.indexOf(destino);

        if (i >= 0 && j >= 0) {
            matriz[i][j] = 1;
            matriz[j][i] = 1;
        }
    }

    public void imprimirMatriz() {
        System.out.println("Matriz de Adyacencia:");

        for (int i = 0; i < vertices.size(); i++) {
            for (int j = 0; j < vertices.size(); j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        GrafoMatriz grafo = new GrafoMatriz(4);

        grafo.agregarVertice("A");
        grafo.agregarVertice("B");
        grafo.agregarVertice("C");
        grafo.agregarVertice("D");

        grafo.agregarArista("A", "B");
        grafo.agregarArista("B", "C");
        grafo.agregarArista("C", "D");
        grafo.agregarArista("D", "A");

        grafo.imprimirMatriz();
    }
}
