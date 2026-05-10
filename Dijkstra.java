import java.util.*;

public class Dijkstra {
    public static void main(String[] args) {
        int[][] graph = {
            {0,10,0,5,0},
            {10,0,1,2,0},
            {0,1,0,0,4},
            {5,2,0,0,2},
            {0,0,4,2,0}
        };

        int V=5;
        int[] dist=new int[V];
        boolean[] vis=new boolean[V];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[0]=0;

        for(int i=0;i<V-1;i++){
            int u=-1;
            for(int j=0;j<V;j++)
                if(!vis[j] && (u==-1 || dist[j]<dist[u]))
                    u=j;

            vis[u]=true;

            for(int v=0;v<V;v++)
                if(graph[u][v]!=0 && !vis[v])
                    dist[v]=Math.min(dist[v], dist[u]+graph[u][v]);
        }

        for(int i=0;i<V;i++)
            System.out.println("0 -> "+i+" = "+dist[i]);
    }
}