import java.util.*;
public class TravelTree {
    //Insert NOdes
       public static int Insert(int tree[],int size,int value){
          tree[size]=value;
          size++;
          return size;
       }

       //Here current==root
      public static void Preorder(int tree[],int size,int root){
          if(root>=size){
            return;
          }
            System.out.print(tree[root]+" ");
            int leftchild= 2*root+1;
            int rightchild= 2*root+2;

            Preorder(tree,size,leftchild);
            Preorder(tree,size , rightchild);
          
      }
      //Inorder
      public static void Inorder(int tree[],int size,int root){
        if(root>=size){
            return;
        }
        int leftchild=2*root+1;
        int rightchild=2*root+2;

        Inorder(tree, size, leftchild);
        System.out.println(tree[root]+" ");
        Inorder(tree, size, rightchild);
      } 
      //Postorder
      public static void Postorder(int tree[],int size,int root){
         if(root>=size){
            return;
        }
        int leftchild=2*root+1;
        int rightchild=2*root+2;
        Postorder(tree, size, leftchild);//left
        Postorder(tree, size, rightchild);//right
        System.out.println(tree[root]+" ");//root
      }
    public static void main(String args[]){
       Scanner sc= new Scanner(System.in);
       int size=0;
      
       
       int n,value;
       System.out.println("Enter total no of nodes:");
       n=sc.nextInt();
       int tree[]=new int[n];
       for(int i=0;i<n;i++){
        System.out.print("Enter value for node:");
        value=sc.nextInt();
        size=Insert(tree, size, value);
       }
       
       System.out.print("\n\nPreorder Traversal:");
       Preorder(tree, size, 0);
       System.out.print("\n\nInorder Traversal:");
       Inorder(tree, size, 0);
       System.out.print("\n\nPostorder Traversal:");
       Postorder(tree, size, 0);
       sc.close();


       
    }
}
