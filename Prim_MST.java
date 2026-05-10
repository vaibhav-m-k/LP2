public class Prim_MST {
    public static void main(String[] args) {
        int[][] graph = {
            {0,2,0,6,0},
            {2,0,3,8,5},
            {0,3,0,0,7},
            {6,8,0,0,9},
            {0,5,7,9,0}
        };

        boolean[] selected = new boolean[5];
        selected[0] = true;

        for(int e=0;e<4;e++) {
            int min=999,x=0,y=0;

            for(int i=0;i<5;i++)
                if(selected[i])
                    for(int j=0;j<5;j++)
                        if(!selected[j] && graph[i][j]!=0 && graph[i][j]<min){
                            min=graph[i][j]; x=i; y=j;
                        }

            System.out.println(x+"-"+y+" : "+min);
            selected[y]=true;
        }
    }
}