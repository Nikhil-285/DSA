import java.util.*;
public class queue {
    static int size;
    static int front=-1;
    static int rear=-1;
    static int queue[];
    public static void Enqueue(int value){
      if(rear==size-1){
        System.out.println("Queue Overflow");

      }else{
        if(front==-1){
            front=0;
        }
        rear++;
        queue[rear]=value;
        System.out.println(value+"Inserted in queue");
      }
    }
    public static void Dequeue(){
        if(front==-1 || front>rear){
            System.out.println("Queue Underflow!!");
        }else{
            System.err.println(queue[front]+"Deleted from the QUeue");
            front++;
        }
    }
    public static void Display(){
        if(front==-1){
            System.out.println("Queue is Empty");
        }else{
            for(int i=front;i<=rear;i++){
                System.out.println(queue[i]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size of Queue");
        size=sc.nextInt();
      queue=new int[size];
         int choice,value;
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
                Enqueue(value);
                
                break;
                case 2:
                    Dequeue();
                 break;
                case 3:
                    Display();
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
