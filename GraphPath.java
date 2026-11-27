import java.util.*;

public class GraphPath {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        graphPath();
    }

    private static List<List<Integer>> readGraph(int n, int m) {
            List<List<Integer>> graph = new ArrayList<>();
            for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
            for (int i = 0; i < m; i++) {
                int u = in.nextInt(), v = in.nextInt();
                graph.get(u).add(v); graph.get(v).add(u);
            }
            return graph;
        }

    private static void graphPath() {
            System.out.print("Enter vertices, edges, all undirected edges, then source and target: ");
            int n = in.nextInt(), m = in.nextInt();
            List<List<Integer>> graph = readGraph(n, m);
            int source = in.nextInt(), target = in.nextInt();
            boolean[] seen = new boolean[n];
            Queue<Integer> q = new ArrayDeque<>();
            q.add(source); seen[source] = true;
            while (!q.isEmpty()) {
                int u = q.remove();
                for (int v : graph.get(u)) if (!seen[v]) { seen[v] = true; q.add(v); }
            }
            System.out.println(seen[target] ? "Path exists" : "No path");
        }
}

