
package javaapplication13;

import java.util.*;

class Edge {
    int u, v, peso;
    public Edge(int u, int v, int peso) {
        this.u = u;
        this.v = v;
        this.peso = peso;
    }
}

class UnionFind {
    int[] padre;

    public UnionFind(int n) {
        padre = new int[n];
        for (int i = 0; i < n; i++) {
            padre[i] = i; 
        }
    }

    public int encontrar(int x) {
        if (padre[x] == x) return x;
        return padre[x] = encontrar(padre[x]);
    }

    public boolean unir(int a, int b) {
        int raizA = encontrar(a);
        int raizB = encontrar(b);
        if (raizA == raizB) return false;
        padre[raizB] = raizA;
        return true;
    }
}

public class MSTSimple {
    static int V = 6; // número de vértices
    static ArrayList<Edge> aristas = new ArrayList<>();

    public static int kruskalMST() {
        // ordenar las aristas por peso
        Collections.sort(aristas, new Comparator<Edge>() {
            @Override
            public int compare(Edge a, Edge b) {
                return a.peso - b.peso;
            }
        });

        UnionFind uf = new UnionFind(V);
        int costo = 0;
        int usadas = 0;

        for (int i = 0; i < aristas.size(); i++) {
            Edge e = aristas.get(i);
            if (uf.unir(e.u, e.v)) { 
                costo += e.peso;
                usadas++;
                if (usadas == V - 1) break; 
            }
        }
        return costo;
    }

    public static int primMST(int[][] grafo) {
        boolean[] visitado = new boolean[V];
        int[] minEdge = new int[V]; 

        Arrays.fill(minEdge, Integer.MAX_VALUE);
        minEdge[0] = 0;

        int costo = 0;

        for (int i = 0; i < V; i++) {
            int u = -1;

            for (int j = 0; j < V; j++) {
                if (!visitado[j] && (u == -1 || minEdge[j] < minEdge[u])) {
                    u = j;
                }
            }

            visitado[u] = true;
            costo += minEdge[u];

            for (int v = 0; v < V; v++) {
                if (grafo[u][v] != 0 && !visitado[v] && grafo[u][v] < minEdge[v]) {
                    minEdge[v] = grafo[u][v];
                }
            }
        }
        return costo;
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

        int costoKruskal = kruskalMST();
        int costoPrim = primMST(grafo);

        System.out.println("Costo MST con Kruskal: " + costoKruskal);
        System.out.println("Costo MST con Prim: " + costoPrim);
    }
}

