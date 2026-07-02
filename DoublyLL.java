import java.util.*;
public class DoublyLL {
    Node head;
    class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data=data;
            this.next=null;
            this.prev=null;
        }
    }
    public  void InsertStart(int value){
        Node newnode=new Node(value);

        if(head==null){
            head=newnode;
            return;
        }
        newnode.next=head;
        head.prev=newnode;
        head=newnode;

    }
    public void InsertEnd(int value){
        Node newnode=new Node(value);
        if(head==null){
            head=newnode;
            return;
        }
        Node currnode=head;
        while(currnode.next!=null){
            currnode=currnode.next;
        }
        currnode.next=newnode;
        newnode.prev=currnode;
    }
    public void DeleteStart(){
        if(head==null){
            System.out.println("List is empty!!");
            return;
        }
        if(head.next==null){//only one node present
         head=null;
         return;
        }
        head=head.next;
        head.prev=null;
    }
    public void DeleteEnd(){
        if(head==null){
            System.out.println("List is empty!!");
            return;
        }
        
        if(head.next==null){//only one node present
         head=null;
         return;
        }
        Node currnode=head;
        while(currnode.next!=null){
            currnode=currnode.next;
        }
        currnode.prev.next=null;
    }
    public void Display(){
        if(head==null){
            
            System.out.println("List is empty!!");
            return;
        }
        System.out.print("NULL<->");
        Node temp=head;
        while(temp!=null){
           System.out.print(temp.data+"<->");
           temp=temp.next;
        }
        System.out.print("NULL");

    }
    public static void main(String args[]){
       Scanner sc=new Scanner(System.in);
       DoublyLL dlist=new DoublyLL();
       dlist.InsertStart(3);
       dlist.InsertStart(5);
       dlist.InsertEnd(4);
       dlist.Display();
          
       }
    }

