import java.util.*;
public class linear_search {
    public static void main(String args[]){
        int item;
        int loc=0;
        int arr[]=new int[5];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array elements:");
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter target item:");
        item=sc.nextInt();
        for(int i=0;i<5;i++){
           if (arr[i]==item){
            loc=i;
           }
        }
        if(loc==0){
           System.out.print("Search Unsuccessful");
        }else{
            System.out.println("Item found at location:"+loc);
        }

      sc.close();
    }
}
