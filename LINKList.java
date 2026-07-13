//How the LInked list is created and operation on it
public class LINKList{
   Node head;
   private int size=0;
  
    // Step 1
    class Node {
        int data;// In video they have taken string data type but for my convienience i took int
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null; // saglya nodes ch next null asnar karan at start just the single node is
                              // created and not the list
        }
    }

    // Adding or inserting a node(at start,at last)
    public  void addFirst(int data) {
        // Create a node
        Node newnode = new Node(data);
        // Corner case
        if (head == null) {
            head = newnode;
            size++;
            return;
            
        }
        newnode.next = head;
        head = newnode;
        size++;
       

    }

    public  void addLast(int data) {
        Node newnode = new Node(data);
        // Corner case
        if (head == null) {
            head = newnode;
            ++size;
            return;
        }
        // Traverse the list
        Node currnode = head;
        while (currnode.next != null) {
            currnode = currnode.next;
       
        // When while traversing we find the last node
       
     
    }
     currnode.next = newnode;
        ++size;
}
    //Printing the list
    public  void Printlist(){
        if(head==null){
            System.out.print("List is Empty!");
        }
        Node currnode = head;
        while (currnode != null) {
            
            System.out.print(currnode.data+"->");
            currnode = currnode.next;
        }
        System.out.println("NULL");
        
        
    }
    //Deleting a node in ll
    public void DeleteFirst(){
        if(head==null){
            System.out.println("The List is Empty");
           return;
        }
        size--;
        head=head.next;
        
    }
    public void DeleteLast(){
         if(head==null){
            System.out.println("The List is Empty");
           return;
        }
       size--;
        //When their is only one node present
        if(head.next==null){
            head=null;
            return;
        }
        Node secondlast=head;
        Node lastnode=head.next;
        while(lastnode.next!=null){
            lastnode=lastnode.next;
            secondlast=secondlast.next;
        }
        secondlast.next=null;

    }
    public int getsize(){
        return size;
    }


    public static void main(String args[]) {
        // Step 2
        LL list = new LL();
        list.addFirst(1);
        list.addFirst(3);
         
        list.addLast(5);
         list.Printlist();
         list.DeleteFirst();
       
        System.out.println(list.getsize());
    }
}

