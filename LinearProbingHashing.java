
import java.util.Scanner;

public class LinearProbingHashing{
    int hashTable[];
    int size;
    LinearProbingHashing(int size){
        this.size=size;
        hashTable=new int[size];

        for(int i=0;i<size;i++){
            hashTable[i]=-1;
        }
    }

    void insert(int value){
        int index=value%size;
        while(hashTable[index]!=-1){
            index=(index+1)%size;
        }
        hashTable[index]=value;
    }

    void display(){
        for(int i=0;i<size;i++){
            System.out.println(i+" -> "+hashTable[i]);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        sc.close();
        LinearProbingHashing obj=new LinearProbingHashing(5);
        obj.insert(3);
        obj.insert(4);
        obj.insert(2);
        obj.insert(2);
        obj.insert(2);
        obj.display();
    }
}