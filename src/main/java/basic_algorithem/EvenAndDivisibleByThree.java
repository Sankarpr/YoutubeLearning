package basic_algorithem;

import java.util.Scanner;
import java.util.SortedMap;

public class EvenAndDivisibleByThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String result;
        System.out.println("Enter an integer: ");
        int num= sc.nextInt();
        result = (num % 2 == 0 && num % 3 == 0) ? "Yes, correct" : "No, incorrect";
        System.out.println(result);
    }
}
