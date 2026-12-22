package java_sort;
//inbult sort
import java.util.Arrays;
//import java.util.Collections;
public class java04 {

public static void printarr(int arr[]){
        for(int i = 0; i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }



    public static void main(String[] args) {
        int arr[]= {5,4,1,3,2};
        Arrays.sort(arr);   
       // Arrays.sort(arr,0 ,4);  // sorting index
       //Arrays.sort(arr,Collections.reverseOrder()); //int=Integer

        printarr(arr);
    }
}
