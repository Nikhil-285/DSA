import java.util.*;
public class OpMatrix {
//Input a Matrix
public static void InputMatrix(int[][] a,int rows,int cols,Scanner sc){
    System.out.println("Enter the elements of matrix:");
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            a[i][j]=sc.nextInt();
        }
    }
}
//Display matrix
public static void Display(int[][] mat,int rows,int cols){
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            System.out.print(mat[i][j]+" ");
        }
        System.out.println();
    }
}
//Addition
public static void Addition(int[][] a,int[][] b,int rows,int cols){
    int[][] sum=new int[rows][cols];
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            sum[i][j]=a[i][j]+b[i][j];
        }
    }
    Display(sum, rows, cols);


}
//Subtraction
public static void Subtraction(int[][] a,int[][] b,int rows,int cols){
    int[][] ans=new int[rows][cols];
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            ans[i][j]=a[i][j]-b[i][j];
        }
    }
    Display(ans, rows, cols);

}
//Multiplication
public static void Multiply(int[][] a,int [][] b,int rows ,int cols){
    int [][] mul=new int[rows][cols];
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            mul[i][j]=0;
            for(int k=0;k<cols;k++){
                mul[i][j]+=a[i][k]*b[k][j];
            }
        }
    }
    Display(mul, rows, cols);

}
//Transspose
public static void Transpose(int[][] a,int rows,int cols){
    int[][] trans=new int[cols][rows];
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            trans[j][i]=a[i][j];
        }
    }
    Display(trans, rows, cols);
}
public static void Checksymmetric(int mat[][],int rows){
    boolean symmetric =true;
    for(int i=0;i<rows;i++){
        for(int j=0;j<rows;j++){
            if(mat[i][j]!=mat[j][i]){
               symmetric=false;
               break;
            }
        }

    }
    if(symmetric){
        System.out.println("This is A Symmetric matrix");
    }
}

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int rows;
        int cols;
        System.out.println("enter no. of rows:");
        rows=sc.nextInt();
        System.out.println("Enter NO. of columns:");
        cols=sc.nextInt();
        int[][] mat1=new int[rows][cols];
        int[][] mat2=new int[rows][cols];

        System.out.println("Enter First Matrix:");
        InputMatrix(mat1,rows,cols,sc);
        Display(mat1, rows, cols);
        System.out.println("Enter Second Matrix:");
        InputMatrix(mat2, rows, cols, sc);
        Display(mat2, rows, cols);
        Addition(mat1, mat2, rows, cols);
        Subtraction(mat1, mat2, rows, cols);
        Multiply(mat1, mat2, rows, cols);
        Transpose(mat1, rows, cols);
        Transpose(mat2,rows,cols);
        sc.close();
    }
}
