import java.util.*;

public class DFS {
    static ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
    static boolean[] visited;

    static void dfs(int node) {
        visited[node] = true;
        System.out.print(node + " ");

        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor);
            }
        }
    }

    public static void main(String[] args) {
        int V = 6;
        visited = new boolean[V];

        for (int i = 0; i < V; i++)
            graph.add(new ArrayList<>());

        graph.get(0).addAll(Arrays.asList(2,3));
        graph.get(1).addAll(Arrays.asList(4,5));
        graph.get(2).addAll(Arrays.asList(0,4));
        graph.get(3).addAll(Arrays.asList(0,5));
        graph.get(4).addAll(Arrays.asList(1,2));
        graph.get(5).addAll(Arrays.asList(1,3));

        dfs(4);
    }
}