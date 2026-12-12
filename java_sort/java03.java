package java_sort;
//inserrtio sort

public class java03 {

    public static void printarr(int arr[]){
        for(int i = 0; i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
  
    public static void insertionsort(int arr[]){
        for(int i=1; i<arr.length;i++){
            int curr = arr[i];
            int j = i-1;
            while(j>=0 && curr > arr[j]){
                arr[j+1]=arr[j];
             j--;
            }
            arr[j+1] = curr;
        }
    }
    
    public static void main(String[] arg){
        int arr[]= {5,4,1,3,2};
insertionsort(arr);
printarr(arr);
    }
    
}
