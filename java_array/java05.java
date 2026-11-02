package java_array;


//binary search

public class java05 {

    public static int binarysearch(int number[],int key){
        int start=0,end=number.length-1;

    while (start<=end) {
       int mid =(start+end)/2;

       if(number[mid]==key){
        return mid;
       }
       if(number[mid] < key){
         start =mid+1;

       }
       else{
        end = mid -1;
       }
    } 
    return -1;
       
    }
    public static void main(String arg[]){
int number[] = {2,3,4,6,10,12};
int key = 99;
System.out.println("index number is : " + binarysearch( number,key));

    }
}
