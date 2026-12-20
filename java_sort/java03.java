package java_sort;
//insertion sort

public class java03 {

    public static void printarr(int arr[]){
        for(int i = 0; i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void insertionsort(int arr[]){
        for(int i=1; i<arr.length;i++){
            int curr = arr[i];
            int j = i-1; // j=pre
            // find out correct pos to insert
            while(j>=0 && curr < arr[j]){
                arr[j+1]=arr[j]; // push back     
             j--;
            }
            //insertion
            arr[j+1] = curr;
        }
    }
 public static void main(String[] arg){
  int arr[]= {5,4,1,3,2};
     insertionsort(arr);
     printarr(arr);
    }
}
