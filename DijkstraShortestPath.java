import java.util.*;

public class DijkstraShortestPath {
    
    static class Edge implements Comparable<Edge> {
        int vertex;
        int weight;
        
        Edge(int vertex, int weight) {
            this.vertex = vertex;
            this.weight = weight;
        }
        
        @Override
        public int compareTo(Edge other) {
            return Integer.compare(this.weight, other.weight);
        }
    }
    
    public static void dijkstra(int[][] graph, int start) {
        int n = graph.length;
        int[] dist = new int[n];
        int[] prev = new int[n];
        boolean[] visited = new boolean[n];
        
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);
        dist[start] = 0;
        
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        pq.offer(new Edge(start, 0));
        
        while (!pq.isEmpty()) {
            Edge current = pq.poll();
            int u = current.vertex;
            
            if (visited[u]) continue;
            visited[u] = true;
            
            for (int v = 0; v < n; v++) {
                if (graph[u][v] != Integer.MAX_VALUE && !visited[v]) {
                    int newDist = dist[u] + graph[u][v];
                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                        prev[v] = u;
                        pq.offer(new Edge(v, newDist));
                    }
                }
            }
        }
        
        printResults(dist, prev, start);
    }
    
    private static void printResults(int[] dist, int[] prev, int start) {
        char[] vertices = {'A', 'B', 'C', 'D', 'E', 'F'};
        
        System.out.println("Shortest paths from vertex " + vertices[start] + ":\n");
        System.out.printf("%-10s %-15s %-20s%n", "Vertex", "Distance", "Path");
        System.out.println("=".repeat(50));
        
        for (int i = 0; i < dist.length; i++) {
            System.out.printf("%-10s %-15s ", 
                vertices[i], 
                dist[i] == Integer.MAX_VALUE ? "INF" : dist[i]);
            
            if (dist[i] != Integer.MAX_VALUE) {
                printPath(prev, i, vertices);
            } else {
                System.out.print("No path");
            }
            System.out.println();
        }
    }
    
    private static void printPath(int[] prev, int vertex, char[] vertices) {
        List<Character> path = new ArrayList<>();
        int current = vertex;
        
        while (current != -1) {
            path.add(vertices[current]);
            current = prev[current];
        }
        
        Collections.reverse(path);
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));
            if (i < path.size() - 1) System.out.print(" -> ");
        }
    }
    
    public static void main(String[] args) {
        int INF = Integer.MAX_VALUE;
        
        int[][] graph = {
            // A   B   C   D   E   F
            {  0,  7,  9, INF, INF, 14}, // A
            {  7,  0, 10, 15, INF, INF}, // B
            {  9, 10,  0, 11, INF,  2},  // C
            {INF, 15, 11,  0,  6, INF},  // D
            {INF, INF, INF,  6,  0,  9},  // E
            { 14, INF,  2, INF,  9,  0}   // F
        };
        
        // Run Dijkstra's algorithm from vertex A (index 0)
        dijkstra(graph, 0);
    }
}
