import java.util.*;
public class BFS {
    public static void B_firstsearch(int graph[][],int start,int totalnode){
        boolean visited[]=new boolean[totalnode];
        int queue[]=new int[totalnode];
        int front=0;
        int rear=0;
        visited[start]=true;//Ready State
        queue[rear]=start;
        rear++;
        while(front<rear){
            int current=queue[front];
            front++;//The first element on queue will get virtually deleted
            System.out.println(current+" ");
            for(int i=0;i<totalnode;i++){
                if(graph[current][i]==1 && !visited[i]){
                    visited[i]=true;
                    queue[rear]=i;
                    rear++;
                }
            }
        }
    } 
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Total vertices in graph:");
        int totalnode=sc.nextInt();
        int graph[][]=new int[totalnode][totalnode];
        System.out.println("Enter the adjacency Matrix:");
        for(int i=0;i<totalnode;i++){
            for(int j=0;j<totalnode;j++){
                graph[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter Starting node:");
        int start=sc.nextInt();
        System.out.println("BFS Traversal:");
        B_firstsearch(graph, start, totalnode);
    }
}
