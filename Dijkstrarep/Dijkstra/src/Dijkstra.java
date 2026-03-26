import java.util.*;

public class Dijkstra {
    static final int INF = Integer.MAX_VALUE;

    public static void main(String[] args) {
        int[][] graph = {
                {0, 7, 9, INF, INF, 14},
                {7, 0, 10, 15, INF, INF},
                {9, 10, 0, 11, INF, 2},
                {INF, 15, 11, 0, 6, INF},
                {INF, INF, INF, 6, 0, 9},
                {14, INF, 2, INF, 9, 0}
        };

        dijkstra(graph, 0);
    }

    static void dijkstra(int[][] graph, int start) {
        int n = graph.length;

        int[] dist = new int[n];
        int[] parent = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, INF);
        Arrays.fill(parent, -1);

        dist[start] = 0;

        for (int i = 0; i < n; i++) {
            int u = -1;

            for (int j = 0; j < n; j++) {
                if (!visited[j] && (u == -1 || dist[j] < dist[u])) {
                    u = j;
                }
            }

            visited[u] = true;

            for (int v = 0; v < n; v++) {
                if (graph[u][v] != INF && !visited[v]) {
                    int newDist = dist[u] + graph[u][v];

                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                        parent[v] = u;
                    }
                }
            }
        }

        printResult(dist, parent, start);
    }

    static void printResult(int[] dist, int[] parent, int start) {
        char[] vertices = {'A','B','C','D','E','F'};

        System.out.println("Кратчайшие расстояния и пути:\n");

        for (int i = 0; i < dist.length; i++) {
            System.out.print("A -> " + vertices[i] +
                    " = " + dist[i] + " | Путь: ");

            printPath(parent, i, vertices);
            System.out.println();
        }
    }

    static void printPath(int[] parent, int v, char[] vertices) {
        if (v == -1) return;

        printPath(parent, parent[v], vertices);
        System.out.print(vertices[v] + " ");
    }
}