package java_array;
//Max subarray (brute force) 

public class java09 {
   
public static void maxsubarraysum(int arr[]) {
 int maxsum = Integer.MIN_VALUE;
 for(int i= 0; i<arr.length; i++){
    for(int j = i; j<arr.length; j++){
        int sum= 0;

        for(int k= i; k<=j; k++){
            sum = arr[k] + sum;
             
        System.out.println(sum);
        }
        System.out.println();

        if(maxsum < sum){
            maxsum=sum;
        }
    }
 }
  
 System.out.println("max sum = "+ maxsum);


}
    public static void main(String[] args) {
        int  arr []= {2,4,6,8,10};
        
    maxsubarraysum(arr);
    
    }
}
