import java.util.*;
public class Deeque {
    static int deque[];
    static int size;
    static int front=-1;
    static int rear=-1;
    public static void InsertFirst(int value){
        if((front==0 && rear==size-1)||(front==rear+1)){
            System.out.println("Queue Overflow");
            return;
        }
        if(front==-1){
            front=0;
            rear=0;
        }
        //MAIN CIRCULAR MOVE(MAIN LOGIC DEQUE)
        else if(front==0){
            front=size-1;
        }else{
            front--;
        }
        deque[front]=value;
        System.out.println(value+"INserted at beginning!");
    }
    public static void InsertLast(int value){
           if((front==0 && rear==size-1)||(front==rear+1)){
            System.out.println("Queue Overflow");
            return;
        }
        if(front==-1){
            front=0;
            rear=0;
        }
        //MAIN CIRCULAR MOVE(MAIN LOGIC DEQUE)
        else if(rear==size-1){
            rear=0;
        }else{
            rear++;
        }  
        deque[rear]=value;
         System.out.println(value+"INserted at end!");


    }
    public static void DeleteFirst(){
        if(front==-1){
            System.out.println("Deque is Empty");
            return;
        }
        System.out.println(deque[front]+"Deleted from beginning");
        if(front==rear){
            front=-1;
            rear=-1;
        }else if(front==size-1){
            front=0;
        }else{
            front++;
        }
    }
    public static void DeleteLast(){
        if(front==-1){
            System.out.println("Deque is Empty");
            return;
        }
        System.out.println(deque[rear]+"Deleted from the end");
        if(front==rear){
            front=-1;
            rear=-1;
        }else if(rear==0){
            rear=size-1;
        }else{
            rear--;
        }
    }
    public static void Display(){
        int i=front;
        for(int count=0;count<size;count++){
            System.out.println(deque[i]);
            i=(i+1)%size;
        }
        System.out.println();
    }
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the size of deque:");
    size=sc.nextInt();
    deque=new int[size];
    int value,choice;
     do {
            System.out.println("\n--- DEQUE MENU ---");
            System.out.println("1. Insert at Beginning");
            System.out.println("2. Insert at End");
            System.out.println("3. Delete at Beginning");
            System.out.println("4. Delete at End");
            System.out.println("5. Display");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter value: ");
                    value = sc.nextInt();
                    InsertFirst(value);
                    break;

                case 2:
                    System.out.print("Enter value: ");
                    value = sc.nextInt();
                    InsertLast(value);
                    break;

                case 3:
                    DeleteFirst();
                    break;

                case 4:
                    DeleteLast();
                    break;

                case 5:
                    Display();
                    break;

                case 6:
                    System.out.println("Program Ended");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 6);
        sc.close();

    }
}
