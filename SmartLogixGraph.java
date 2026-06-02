import java.util.*;

public class SmartLogixGraph {
    private int vertices;
    private LinkedList<NodeTarget>[] adjLists;
    private Map<Integer, String> hubNames;

    static class NodeTarget {
        int id;
        NodeTarget(int id) { this.id = id; }
    }

    public SmartLogixGraph(int vertices) {
        this.vertices = vertices;
        adjLists = new LinkedList[vertices];
        for (int i = 0; i < vertices; i++) {
            adjLists[i] = new LinkedList<>();
        }
        hubNames = new HashMap<>();
    }

    public void addHubName(int id, String name) {
        hubNames.put(id, name);
    }

    public void addRoute(int src, int dest) {
        adjLists[src].add(new NodeTarget(dest));
        adjLists[dest].add(new NodeTarget(src));
    }

    public void runBFS(int startId) {
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();

        visited[startId] = true;
        queue.add(startId);

        System.out.println("--- Initiating BFS Discovery from: " + hubNames.get(startId) + " ---");
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.println("Discovered Hub Option -> ID: " + current + ", Location: " + hubNames.get(current));

            for (NodeTarget neighbor : adjLists[current]) {
                if (!visited[neighbor.id]) {
                    visited[neighbor.id] = true;
                    queue.add(neighbor.id);
                }
            }
        }
    }

    public void runDFS(int startId) {
        boolean[] visited = new boolean[vertices];
        System.out.println("\n--- Initiating DFS Cluster Isolation from: " + hubNames.get(startId) + " ---");
        dfsHelper(startId, visited);
    }

    private void dfsHelper(int id, boolean[] visited) {
        visited[id] = true;
        System.out.println("Explored Network Node -> ID: " + id + ", Location: " + hubNames.get(id));

        for (NodeTarget neighbor : adjLists[id]) {
            if (!visited[neighbor.id]) {
                dfsHelper(neighbor.id, visited);
            }
        }
    }

    public static void main(String[] args) {
        SmartLogixGraph graph = new SmartLogixGraph(5);
        
        graph.addHubName(0, "Regional-Hub: Hyderabad");
        graph.addHubName(1, "Regional-Hub: Bangalore");
        graph.addHubName(2, "Regional-Hub: Chennai");
        graph.addHubName(3, "Distribution-Depot: Mumbai");
        graph.addHubName(4, "Distribution-Depot: Delhi");

        // Infrastructure routes
        graph.addRoute(0, 1);
        graph.addRoute(0, 2);
        graph.addRoute(3, 4);

        System.out.println("GRAPH TRAVERSAL INITIALIZATION (SmartLogix Recommendation Network)");
        
        // Run lookups
        graph.runBFS(0);
        graph.runDFS(3);

        System.out.println("\nProcess finished with exit code 0");
    }
}
