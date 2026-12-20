package java_sort;


    public class java003 {

    public static void printarr(int arr[]){
        for(int i = 0; i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void insertionsort(int arr[]){
        for(int i=0; i<arr.length;i++){
            int j = i; // j=pre
            // find out correct pos to insert
            while(j>0 && arr[j-1]> arr[j]){
                int temp = arr[j];
                arr[j]= arr[j-1];
                arr[j-1]=temp;    
             j--;
            }
            }
    }
 public static void main(String[] arg){
  int arr[]= {5,4,1,3,2};
     insertionsort(arr);
     printarr(arr);
    }
}


