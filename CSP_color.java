public class CSP_color {
    static int V=4, M=3;
    static int[][] graph={
        {0,1,1,1},
        {1,0,1,0},
        {1,1,0,1},
        {1,0,1,0}
    };
    static int[] color=new int[V];

    static boolean safe(int node,int c){
        for(int i=0;i<V;i++)
            if(graph[node][i]==1 && color[i]==c)
                return false;
        return true;
    }

    static boolean solve(int node){
        if(node==V) return true;

        for(int c=1;c<=M;c++){
            if(safe(node,c)){
                color[node]=c;
                if(solve(node+1)) return true;
                color[node]=0;
            }
        }
        return false;
    }

    public static void main(String[] args){
        solve(0);
        for(int i=0;i<V;i++)
            System.out.println("Vertex "+i+" -> "+color[i]);
    }
}