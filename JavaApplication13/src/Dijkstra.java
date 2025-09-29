import java.util.*;

class DijkstraSimple {
    static int V = 5; 

    public static void dijkstra(int[][] grafo, int origen) {
        int[] dist = new int[V];     
        boolean[] visitado = new boolean[V];
        int[] padre = new int[V];   


        for (int i = 0; i < V; i++) {
            dist[i] = Integer.MAX_VALUE;
            padre[i] = -1;
            visitado[i] = false;
        }
        dist[origen] = 0;

        for (int i = 0; i < V - 1; i++) {

            int u = -1;
            int minDist = Integer.MAX_VALUE;
            for (int j = 0; j < V; j++) {
                if (!visitado[j] && dist[j] < minDist) {
                    minDist = dist[j];
                    u = j;
                }
            }

            if (u == -1) break;
            visitado[u] = true;

            for (int v = 0; v < V; v++) {
                if (grafo[u][v] > 0 && !visitado[v]) { 
                    int nuevaDist = dist[u] + grafo[u][v];
                    if (nuevaDist < dist[v]) {
                        dist[v] = nuevaDist;
                        padre[v] = u;
                    }
                }
            }
        }

        System.out.println("Resultados de Dijkstra desde el vértice " + origen + ":");
        for (int i = 0; i < V; i++) {
            System.out.print("Distancia a " + i + " = " + dist[i] + " | Camino: ");
            imprimirCamino(padre, i);
            System.out.println();
        }
    }

    public static void imprimirCamino(int[] padre, int destino) {
        Stack<Integer> pila = new Stack<>();
        int actual = destino;
        while (actual != -1) {
            pila.push(actual);
            actual = padre[actual];
        }
        while (!pila.isEmpty()) {
            System.out.print(pila.pop());
            if (!pila.isEmpty()) System.out.print(" → ");
        }
    }

    public static void main(String[] args) {

        int[][] grafo = new int[V][V];

        grafo[0][1] = 10;
        grafo[0][4] = 3;
        grafo[1][2] = 2;
        grafo[1][4] = 4;
        grafo[2][3] = 9;
        grafo[3][2] = 7;
        grafo[4][1] = 1;
        grafo[4][2] = 8;
        grafo[4][3] = 2;

        dijkstra(grafo, 0);
    }
}
