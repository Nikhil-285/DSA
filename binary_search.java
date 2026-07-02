import java.util.*;
public class binary_search {
    public static void Binary_Search(int arr[],int item,int n){
           int beg=0;
           int end=n-1;
           int mid=0;
        while(beg<=end && arr[mid]!=item){
           mid=(beg+end)/2;
           if(item<arr[mid]){
            end=mid-1;
           }else{
            beg=mid+1;
           }
        }
        if(arr[mid]==item){
            
            System.out.println("Search Successful item at Location:"+mid);
        }else{
            System.out.println("Search Unsuccessful");
        }
    }
    public static void main(String args[]){
        
      
     Scanner sc=new Scanner(System.in);
    System.out.println("Enter Size of Array:");
    int n=sc.nextInt();
      int arr[]=new int[n];
    System.out.println("Enter array Elements:");
    for(int i=0;i<n;i++){
      arr[i]=sc.nextInt();
    }
    System.out.println("Enter Target Item:");
    int item=sc.nextInt();
    Binary_Search(arr, item, n);
    sc.close();

    }
}
