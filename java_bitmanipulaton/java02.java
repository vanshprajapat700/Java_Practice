package java_bitmanipulaton;

    //Set bit

public class java02 {
    public static void main(String[] args) {
        int n = 5;
        int pos = 1;
        int bitmask = 1<<pos;

        int newnumber = bitmask | n;
        System.out.println(newnumber);
    }
    
}
