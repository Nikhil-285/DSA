import java.util.*;
public class StackLL {
    
    static Node top=null;
   class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
    }
   
   }
   public  void push(int value){
    Node newnode=new Node(value);    
        newnode.data=value;
        newnode.next=top;
        top=newnode;
        System.out.print(value+"Pushed on to Stack!");
   }
   public  void pop(){
    if(top==null){
        System.out.println("List is Empty 'Underflow' ");
    }else{
        System.out.println(top.data+"Popped from stack");
        top=top.next;
    }
   }
   public  void display(){
    if(top==null){
        System.out.println("Stack is empty");
        
    }else{
        Node temp=top;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("NULL");
    }
   }

    public static void main(String args[]){
Scanner sc=new Scanner(System.in);
StackLL list=new StackLL();
int choice,value;
do{
    System.out.println("-------Stack Using Linked List-------");
    System.out.println("1.push");
     System.out.println("2.pop");
      System.out.println("3.display");
       System.out.println("4.exit");
        System.out.println("Please Enter your Choice:");
        choice=sc.nextInt();
        switch (choice) {
            case 1:
                System.out.println("Enter the value:");
                value=sc.nextInt();
                list.push(value);    
                break;
            case 2:
                list.pop();
                break;
            case 3:
                list.display();
                break;
            case 5:
                System.out.print("Exiting from Stack!!");
                break;            
        
            default:
                System.out.println("Invalis Choice!!");
                break;
        }
}while(choice!=5);
sc.close();
    }
}
