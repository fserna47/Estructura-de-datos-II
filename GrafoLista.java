import java.util.*;

public class GrafoLista {

    private HashMap<String, List<String>> grafo;

    public GrafoLista() {
        grafo = new HashMap<>();
    }

    public void agregarVertice(String v) {
        if (!grafo.containsKey(v)) {
            grafo.put(v, new ArrayList<>());
        }
    }

    public void agregarArista(String origen, String destino) {
        if (grafo.containsKey(origen) && grafo.containsKey(destino)) {
            grafo.get(origen).add(destino);
            grafo.get(destino).add(origen);
        }
    }

    public void mostrarGrafo() {
        System.out.println("Lista de Adyacencia:");

        for (String vertice : grafo.keySet()) {
            System.out.print(vertice + " -> ");
            System.out.println(grafo.get(vertice));
        }
    }

    


    public static void main(String[] args) {

        GrafoLista grafo = new GrafoLista();

        grafo.agregarVertice("A");
        grafo.agregarVertice("B");
        grafo.agregarVertice("C");
        grafo.agregarVertice("D");

        grafo.agregarArista("A", "B");
        grafo.agregarArista("A", "C");
        grafo.agregarArista("B", "D");

        grafo.mostrarGrafo();
    }
}
