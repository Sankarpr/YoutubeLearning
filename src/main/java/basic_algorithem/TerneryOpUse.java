package basic_algorithem;

import java.sql.Struct;
import java.util.Scanner;

public class TerneryOpUse {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Please Enter the integer number: ");
        int num = sc.nextInt();
        String ans;
        ans=(num % 2 == 0 ) ? "Even" :  "Odd";
        System.out.println(ans);
    }
}
