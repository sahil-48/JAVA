import java.util.*;

public class GraphBfsDfs {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        graphBfsDfs();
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

    private static void dfs(List<List<Integer>> graph, int u, boolean[] seen) {
            seen[u] = true; System.out.print(u + " ");
            for (int v : graph.get(u)) if (!seen[v]) dfs(graph, v, seen);
        }

    private static void graphBfsDfs() {
            System.out.print("Enter vertices, edges, then each undirected edge, then start vertex: ");
            int n = in.nextInt(), m = in.nextInt();
            List<List<Integer>> graph = readGraph(n, m);
            int start = in.nextInt();
            boolean[] seen = new boolean[n];
            Queue<Integer> q = new ArrayDeque<>();
            q.add(start); seen[start] = true;
            System.out.print("BFS: ");
            while (!q.isEmpty()) {
                int u = q.remove(); System.out.print(u + " ");
                for (int v : graph.get(u)) if (!seen[v]) { seen[v] = true; q.add(v); }
            }
            Arrays.fill(seen, false);
            System.out.print("\nDFS: ");
            dfs(graph, start, seen);
            System.out.println();
        }
}

