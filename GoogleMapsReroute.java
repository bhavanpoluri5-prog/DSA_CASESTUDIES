import java.util.*;

public class GoogleMapsReroute {

    static final int V = 7;

    static int minDistance(int[] dist, boolean[] visited) {
        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int v = 0; v < V; v++) {
            if (!visited[v] && dist[v] < min) {
                min = dist[v];
                minIndex = v;
            }
        }
        return minIndex;
    }

    static void dijkstra(int[][] graph, int src) {

        int[] dist = new int[V];
        boolean[] visited = new boolean[V];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        for (int count = 0; count < V - 1; count++) {

            int u = minDistance(dist, visited);
            visited[u] = true;

            for (int v = 0; v < V; v++) {
                if (!visited[v] &&
                        graph[u][v] != 0 &&
                        dist[u] != Integer.MAX_VALUE &&
                        dist[u] + graph[u][v] < dist[v]) {

                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }

        String[] locations = {
                "IND", "KOR", "MGR",
                "HSR", "BTM", "SRJ", "EC"
        };

        System.out.println("Shortest Distance from KOR:");

        for (int i = 0; i < V; i++) {
            System.out.println(locations[i] + " = " + dist[i]);
        }

        System.out.println("\nShortest Distance to EC = "
                + dist[6] + " Minutes");
    }

    public static void main(String[] args) {

        int[][] graph = {

        //IND KOR MGR HSR BTM SRJ EC

        {0, 8, 0, 0, 0, 14, 0},   // IND
        {8, 0, 6, 5, 0, 0, 0},    // KOR
        {0, 6, 0, 0, 9, 0, 0},    // MGR (HSR road closed)
        {0, 5, 0, 0, 4, 6, 0},    // HSR
        {0, 0, 9, 4, 0, 0, 12},   // BTM
        {14,0, 0, 6, 0, 0, 15},   // SRJ
        {0, 0, 0, 0, 12,15, 0}    // EC
        };

        dijkstra(graph, 1); // Source = KOR
    }
}