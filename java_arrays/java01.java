package java_arrays;
import java.util.*;
public class java01 {

    public static boolean search(int matrix[][],int key){
        for(int i=0; i<matrix.length; i++){
        for(int j=0; j<matrix[0].length; j++){
            if(matrix[i][j]==key){
              System.out.println("at cell("+i+","+j+")");  
              return true;
            }
    }
}
System.out.println("not found");
 return false;

    }  
    public static void main(String arg[]){
        int matrix[][] = new int[3][3];
        int n = matrix.length, m = matrix[0].length; //3,3

     Scanner sc = new Scanner(System.in);
     for(int i=0; i<n; i++){
        for(int j=0; j<m; j++){
            matrix[i][j]= sc.nextInt();
        }
     }

     //output
     for(int i=0; i<n; i++){
        for(int j=0; j<m; j++){
            System.out.print(matrix[i][j] +" "); 
    }
    System.out.println();
}
  search(matrix,56);
  sc.close();
}
}
