import java.util.*;
public class preTree {
    

static int top=-1;
    //Push Operation
    public static void Push(int stack[],int n,int value){
     if(top==n-1){
        System.out.println("Overflow!!");
     }else{
        top++;
        stack[top]=value;
        System.out.println(value+"Inserted ont0 stack!");
     }
    }
    public static void Pop(int stack[]){
        if(top==-1){
         System.out.println("Stack Underflow!");
        }else{
            System.out.println(stack[top]+"Popped  from Stack");
            top--;
        }
    }
    public static void Display(int stack[],int n){
        if(top==-1){
            System.out.println("Stack Underflow!");
        }else{
        for(int i=top;i>=0;i--){
         System.out.println(stack[i]);
        }
    }
    }
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);

    int n;
    System.out.println("Enter Size of stack:");
    n=sc.nextInt();
    int[] stack=new int[n];
    int value;
    int choice;
    do{
        System.out.println("Stack Menu!!");
        System.out.println("1.Push");
        System.out.println("2.Pop");
        System.out.println("3.Display");
        System.out.println("4.Exit");

        System.out.println("Enter your choice:");
        choice=sc.nextInt();
        switch (choice) {
            case 1:
                System.err.println("Enter Value:");
                value=sc.nextInt();
                Push(stack, n, value);
                break;
            case 2:
                Pop(stack);
                break;    
            case 3:
                Display(stack, n);
                break;
            case 4: 
                 System.out.println("Exiting from Stack Menu!!"); 
                 break;  
            default:
                System.out.println("Invalid INput!!");
                break;
        }
    }while(choice!=4);
    sc.close();
}
}

