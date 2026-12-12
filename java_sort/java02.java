package java_sort;
//selection sort
public class java02 {
public static void selectionSort(int arr[]){
 for(int i=0; i<arr.length; i++){
    int Minpos = i;
    for(int j=i+1; j<arr.length; j++){
        if(arr[Minpos]>arr[j]){
            Minpos=j;

        }
    }
    //swap
    int temp=arr[Minpos];
    arr[Minpos]=arr[i];
    arr[i]=temp;

 }

}
public static void printarr(int arr[]){
        for(int i=0; i<arr.length;i++){
            System.out .print(arr[i]+" ");


        }
    }

    
public static void main (String[]arg){
    int arr[] = {5,4,1,3,2};
selectionSort(arr);
printarr(arr);
}
}
