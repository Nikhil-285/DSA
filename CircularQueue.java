import java.util.*;
public class CircularQueue {
    static int front=-1;
    static int rear=-1;
    static int queue[];
    static int capacity=4;
    static int arraysize;

    public static void Enqueue(int value){
        if(front==-1){
            front=0;
        }
        if(arraysize==capacity){
            System.out.println("THe Queue is full!");
            return;
        }else{
            rear=(rear+1)%capacity;
            queue[rear]=value;
            System.out.println(value+"Added in the queue!");
        }
        arraysize++;
    }
    public static void Dequeue(){
        if(arraysize==0){
            System.out.println("queue is empty");
            return;

        }else{
            System.out.println(queue[front]+"Deleted from the queue!");
            front=(front+1)%capacity;
        }
        arraysize--;
        if(arraysize==0){
            front=-1;
            rear=-1;
        }
    }
    public static void Display(){
        if(arraysize==0){
            System.out.println("Queue is Empty");
        }else{


            //Very important in terms of queue
            //new method to print
            int i=front;
            for(int count=front;count<arraysize;count++){
                System.out.print(queue[i]+" ");
                i=(i+1)%capacity;
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
   Scanner sc=new Scanner(System.in);
     queue=new int[capacity];
   int value,choice;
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
