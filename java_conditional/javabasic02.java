package java_conditional;

import java.util.*;

public class javabasic02 {

    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        if (a % 2 == 0) {
            System.out.println("even");

        } else {
            System.out.println("odd");
        }
        sc.close();

    }
}
