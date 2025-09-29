import java.util.*;

class Edge {
    int u, v, peso;
    public Edge(int u, int v, int peso) {
        this.u = u;
        this.v = v;
        this.peso = peso;
    }
}

public class PrimMST {
    static int V = 6; 
    static ArrayList<Edge> aristas = new ArrayList<>();

    public static void primMST(int[][] grafo, int inicio) {
        boolean[] visitado = new boolean[V];
        int[] minEdge = new int[V];  
        int[] parent = new int[V];   

        Arrays.fill(minEdge, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        minEdge[inicio] = 0; 

        int costoTotal = 0;

        for (int i = 0; i < V; i++) {
            int u = -1;

            for (int j = 0; j < V; j++) {
                if (!visitado[j] && (u == -1 || minEdge[j] < minEdge[u])) {
                    u = j;
                }
            }

            visitado[u] = true;
            costoTotal += minEdge[u];

            if (parent[u] != -1) {
                System.out.println("Seleccionada arista: (" + parent[u] + " - " + u + 
                                   ") con peso " + minEdge[u]);
            }

            for (int v = 0; v < V; v++) {
                if (grafo[u][v] != 0 && !visitado[v] && grafo[u][v] < minEdge[v]) {
                    minEdge[v] = grafo[u][v];
                    parent[v] = u;
                }
            }
        }

        System.out.println("Costo total del MST: " + costoTotal);
        System.out.println("---------------------------------");
    }

    public static void main(String[] args) {

        aristas.add(new Edge(0,1,6));
        aristas.add(new Edge(0,2,1));
        aristas.add(new Edge(0,3,5));
        aristas.add(new Edge(1,2,2));
        aristas.add(new Edge(1,4,5));
        aristas.add(new Edge(2,3,2));
        aristas.add(new Edge(2,4,6));
        aristas.add(new Edge(3,5,4));
        aristas.add(new Edge(4,5,3));

        int[][] grafo = new int[V][V];
        for (Edge e : aristas) {
            grafo[e.u][e.v] = e.peso;
            grafo[e.v][e.u] = e.peso; 
        }


        System.out.println("Ejecutando Prim desde el vértice 0:");
        primMST(grafo, 0);

        System.out.println("Ejecutando Prim desde el vértice 2:");
        primMST(grafo, 2);
    }
}
