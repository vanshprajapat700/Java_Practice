package java_bitmanipulaton;
import java.util.*;
public class java04 {
    public static void main(String[] args) {
        int n = 5;
        Scanner sc = new Scanner(System.in);
        int oper = sc.nextInt();
        // oper=1:set  oper=0:clear
        int pos = 1;
        int bitmask = 1<<pos;
        if(oper ==1){
            //set
            int newnumber = bitmask | n;
            System.out.println(newnumber);
        }else{
            //clear
            int newbitmask = ~(bitmask);
            int newnumber = newbitmask & n;
            System.out.println(newnumber);
        }
      sc.close();
    }
}
