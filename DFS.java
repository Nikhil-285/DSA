import java.util.*;
public class DFS {
    public static void Dfirstsearch(int graph[][],int start,int totalnodes ){
        boolean visited[]=new boolean[totalnodes];
        int stack[]=new int[totalnodes];
        int top=-1;
        top++;
        stack[top]=start;//push
        while(top!=-1){
            int current=stack[top];//pop
            top--;
            if(!visited[current]){
                visited[current]=true;
                System.out.print(current+" ");
            }
            for(int i=totalnodes-1;i>=0;i--){
                if(graph[current][i]==1 && !visited[i]){
                    top++;
                    stack[top]=i;//pushing neighbours of start
                }
            }
        }

    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int totalnodes;
        System.out.println("Enter total no of vertices:");
        totalnodes=sc.nextInt();
       int graph[][]=new int[totalnodes][totalnodes];
       System.out.println("Enter the adjacency matrix:");
       for(int i=0;i<totalnodes;i++){
        for(int j=0;j<totalnodes;j++){
            graph[i][j]=sc.nextInt();
        }
       }
       System.out.println("Enter the starting node:");
       int start=sc.nextInt();
       Dfirstsearch(graph, start, totalnodes);
    }
}
