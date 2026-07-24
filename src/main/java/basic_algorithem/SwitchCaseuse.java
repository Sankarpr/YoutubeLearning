package basic_algorithem;

import java.util.Scanner;

public class SwitchCaseuse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter integer number: ");
        int n= sc.nextInt();
        switch (n){
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("Monday");
                break;
            case 3:
                System.out.println("Tuesday");
                break;
            case 4:
                System.out.println("Wednesday");
                break;

            default:
                System.out.println("Have a gd day");
        }
    }
}
