import java.util.*;

public class BFSShortestPath {
    static int V = 6; 

    public static void bfsShortestPath(List<List<Integer>> grafo, int origen, int destino) {
        boolean[] visitado = new boolean[V];
        int[] padre = new int[V]; 
        Arrays.fill(padre, -1);

        Queue<Integer> cola = new LinkedList<>();
        cola.add(origen);
        visitado[origen] = true;

        while (!cola.isEmpty()) {
            int u = cola.poll();

            if (u == destino) break;

            for (int v : grafo.get(u)) {
                if (!visitado[v]) {
                    visitado[v] = true;
                    padre[v] = u; 
                    cola.add(v);
                }
            }
        }

        List<Integer> camino = new ArrayList<>();
        int actual = destino;
        while (actual != -1) {
            camino.add(actual);
            actual = padre[actual];
        }
        Collections.reverse(camino);

        System.out.print("Camino más corto → ");
        for (int i = 0; i < camino.size(); i++) {
            System.out.print(camino.get(i));
            if (i < camino.size() - 1) System.out.print(" → ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        List<List<Integer>> grafo = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            grafo.add(new ArrayList<>());
        }

        grafo.get(0).add(1);
        grafo.get(1).add(0);

        grafo.get(0).add(2);
        grafo.get(2).add(0);

        grafo.get(1).add(3);
        grafo.get(3).add(1);

        grafo.get(2).add(3);
        grafo.get(3).add(2);

        grafo.get(3).add(4);
        grafo.get(4).add(3);

        grafo.get(4).add(5);
        grafo.get(5).add(4);

        int origen = 0;
        int destino = 5;

        bfsShortestPath(grafo, origen, destino);
    }
}
