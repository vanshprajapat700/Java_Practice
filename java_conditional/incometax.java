package java_conditional;

import java.util.*;

public class incometax {

    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        int tax;
        int income = sc.nextInt();
        if (income < 500000) {
            tax = 0;

        } else if ((income >= 500000) && (income <= 1000000)) {
            tax = (int) (income * 0.2);

        } else {
            tax = (int) (income * 0.3);
        }
        System.out.println("your tax is :" + tax);
        sc.close();
    }
}