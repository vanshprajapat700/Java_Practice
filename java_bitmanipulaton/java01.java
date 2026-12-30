package java_bitmanipulaton;
 

     //Get bit

public class java01 {
    public static void main(String[] args) {
        int n = 5;
        int pos = 2;
        int bitmask = 1<<pos;

        if((bitmask & n)==0){
            System.out.println("bit is zero");
        }else{
           System.out.println("bit is one"); 
        }
    }
}
 