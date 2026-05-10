import java.util.*;

class Node implements Comparable<Node> {
    int[][] state;
    int g, h;

    Node(int[][] s, int g, int h) {
        this.state = s;
        this.g = g;
        this.h = h;
    }

    int f() { return g + h; }

    public int compareTo(Node other) {
        return this.f() - other.f();
    }
}

public class Astar {

    static int[][] goal = {
        {1,2,3},
        {4,5,6},
        {7,8,0}
    };

    static int heuristic(int[][] s) {
        int h = 0;
        for(int i=0;i<3;i++)
            for(int j=0;j<3;j++) {
                int val = s[i][j];
                if(val != 0) {
                    int x = (val-1)/3;
                    int y = (val-1)%3;
                    h += Math.abs(i-x)+Math.abs(j-y);
                }
            }
        return h;
    }

    static void print(int[][] s) {
        for(int[] row : s) {
            for(int x : row) System.out.print(x + " ");
            System.out.println();
        }
        System.out.println();
    }

    static String key(int[][] s) {
        String k = "";
        for(int[] r : s)
            for(int x : r)
                k += x;
        return k;
    }

    public static void main(String[] args) {

        int[][] start = {
            {1,2,3},
            {4,0,6},
            {7,5,8}
        };

        PriorityQueue<Node> pq = new PriorityQueue<>();
        Set<String> visited = new HashSet<>();

        pq.add(new Node(start, 0, heuristic(start)));

        while(!pq.isEmpty()) {
            Node cur = pq.poll();

            if(visited.contains(key(cur.state))) continue;
            visited.add(key(cur.state));

            print(cur.state);

            if(Arrays.deepEquals(cur.state, goal)) {
                System.out.println("Goal reached!");
                return;
            }

            // find blank
            int x=0,y=0;
            for(int i=0;i<3;i++)
                for(int j=0;j<3;j++)
                    if(cur.state[i][j]==0){ x=i; y=j; }

            int[] dx = {-1,1,0,0};
            int[] dy = {0,0,-1,1};

            for(int k=0;k<4;k++) {
                int nx = x + dx[k];
                int ny = y + dy[k];

                if(nx>=0 && ny>=0 && nx<3 && ny<3) {
                    int[][] newState = new int[3][3];

                    // copy
                    for(int i=0;i<3;i++)
                        for(int j=0;j<3;j++)
                            newState[i][j] = cur.state[i][j];

                    // swap
                    int temp = newState[x][y];
                    newState[x][y] = newState[nx][ny];
                    newState[nx][ny] = temp;

                    pq.add(new Node(newState, cur.g+1, heuristic(newState)));
                }
            }
        }
    }
}