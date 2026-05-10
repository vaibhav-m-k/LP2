import java.util.*;

public class BFS {
    static ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
    static boolean[] visited;

    static void bfsRecursive(ArrayList<Integer> queue) {
        if (queue.isEmpty()) return;

        int node = queue.remove(0);
        System.out.print(node + " ");

        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                visited[neighbor] = true;
                queue.add(neighbor);
            }
        }

        bfsRecursive(queue);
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

        ArrayList<Integer> queue = new ArrayList<>();
        int start = 4;

        visited[start] = true;
        queue.add(start);

        bfsRecursive(queue);
    }
}