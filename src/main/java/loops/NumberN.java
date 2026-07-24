package loops;

import java.util.Scanner;

public class NumberN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start= 1;
        int num= sc.nextInt();
        while(start <= num)
        {
            System.out.println(start);
            start ++;
        }
    }
}
