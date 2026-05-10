public class TSP {
    public static void main(String[] args) {
        int[][] dist = {
            {0,10,15,20},
            {10,0,35,25},
            {15,35,0,30},
            {20,25,30,0}
        };

        int n = 4;
        boolean[] visited = new boolean[n];
        int cost = 0;

        int current = 0;
        visited[0] = true;

        for(int i=0;i<n-1;i++) {
            int min = Integer.MAX_VALUE, next = -1;

            for(int j=0;j<n;j++) {
                if(!visited[j] && dist[current][j] < min) {
                    min = dist[current][j];
                    next = j;
                }
            }

            visited[next] = true;
            cost += min;
            current = next;
            System.out.print(next + " ");
        }

        cost += dist[current][0];
        System.out.println("\nCost: " + cost);
    }
}