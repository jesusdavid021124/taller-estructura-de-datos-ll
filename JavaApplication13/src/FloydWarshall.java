import java.util.*;

public class FloydWarshall {
    static final int INF = 999999;
    static int V = 5; 

    public static void floydWarshall(int[][] grafo) {
        int[][] dist = new int[V][V];
        int[][] siguiente = new int[V][V]; 

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                dist[i][j] = grafo[i][j];
                if (grafo[i][j] != INF && i != j) {
                    siguiente[i][j] = j;
                } else {
                    siguiente[i][j] = -1;
                }
            }
        }


        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        siguiente[i][j] = siguiente[i][k];
                    }
                }
            }
        }

        System.out.println("Matriz de distancias más cortas:");
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (dist[i][j] == INF) {
                    System.out.print("INF ");
                } else {
                    System.out.print(dist[i][j] + " ");
                }
            }
            System.out.println();
        }

        System.out.print("\nCamino mínimo de 0 → 3: ");
        imprimirCamino(0, 3, siguiente);
        System.out.println("\nDistancia total = " + dist[0][3]);
    }

    public static void imprimirCamino(int u, int v, int[][] siguiente) {
        if (siguiente[u][v] == -1) {
            System.out.print("No existe camino");
            return;
        }
        System.out.print(u);
        while (u != v) {
            u = siguiente[u][v];
            System.out.print(" → " + u);
        }
    }

    public static void main(String[] args) {

        int[][] grafo = new int[V][V];

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (i == j) grafo[i][j] = 0;
                else grafo[i][j] = INF;
            }
        }

        grafo[0][1] = 10;
        grafo[0][4] = 3;
        grafo[1][2] = 2;
        grafo[1][4] = 4;
        grafo[2][3] = 9;
        grafo[3][2] = 7;
        grafo[4][1] = 1;
        grafo[4][2] = 8;
        grafo[4][3] = 2;

        floydWarshall(grafo);
    }
}
