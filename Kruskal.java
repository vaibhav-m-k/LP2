import java.util.*;

class Edge {
    int u,v,w;
    Edge(int u,int v,int w){this.u=u;this.v=v;this.w=w;}
}

public class Kruskal {
    static int find(int x,int[] p){
        if(p[x]==x) return x;
        return p[x]=find(p[x],p);
    }

    public static void main(String[] args) {
        int V=5;
        int[] parent=new int[V];
        for(int i=0;i<V;i++) parent[i]=i;

        List<Edge> edges = Arrays.asList(
            new Edge(0,1,2),new Edge(0,3,6),
            new Edge(1,2,3),new Edge(1,4,5)
        );

        edges.sort((a,b)->a.w-b.w);

        for(Edge e: edges){
            if(find(e.u,parent)!=find(e.v,parent)){
                System.out.println(e.u+"-"+e.v+" : "+e.w);
                parent[find(e.u,parent)] = find(e.v,parent);
            }
        }
    }
}