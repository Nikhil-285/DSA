import java.util.Scanner;

public class QueueLL {
    static Node front=null;
    static Node rear=null;
    static int queue[];

    class Node{
        int data;
        Node next;
        Node(int data){
        this.data=data;
        this.next=null;
        }
    }
    public  void Enqueue(int value){
        Node newnode=new Node(value);
        if(front==null){
            front=newnode;
            rear=newnode;
        }else{
            newnode.data=value;
            rear.next=newnode;
            rear=newnode;
        }
        System.out.println(value+"INserted in the queue");
    }
    public void Dequeue(){
        if(front==null ){
            System.out.println("Queue is Empty");

        }else{
            System.out.println(front.data+"Deleted from the queue");
            front=front.next;
            //If Queue becomes empty
            if(front==null){
                rear=null;
                System.out.println("Queue is empty");
            }
        }
    }
    public void Display(){
        if(front==null){
            System.out.print("Queue is Empty");
        }else{
            Node temp=front;
            while(temp!=null){
                System.out.println(temp.data+"->");
                temp=temp.next;
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
     QueueLL list=new QueueLL();
     Scanner sc=new Scanner(System.in);
     int size,value,choice;
     System.out.println("Enter the size of queue:");
     size=sc.nextInt();
     queue=new int[size];
     do{
           System.out.println("-------Queue MEnu------");
           System.out.println("1.Enqueue");
           System.out.println("2.Dequeue");
           System.out.println("3.Display");
           System.out.println("4.Exit");
           System.out.println("Please enter your choice:");
           choice=sc.nextInt();
           switch (choice) {
            case 1:
                System.out.println("Enter the value to inserrt");
                value=sc.nextInt();
                list.Enqueue(value);
                
                break;
                case 2:
                    list.Dequeue();
                 break;
                case 3:
                    list.Display();
                    break;
                case 4:
                    System.out.println("Exiting from the Queue Menu");        
           
            default:
                System.out.println("Invalid Choice");
                break;
           }
         }while(choice!=4);
         sc.close();

    }
}
