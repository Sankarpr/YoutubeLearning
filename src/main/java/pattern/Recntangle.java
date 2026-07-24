package pattern;

import java.util.Scanner;

public class Recntangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter row value: ");
        int r= sc.nextInt();
        System.out.println("Enter Col value: ");
        int c= sc.nextInt();
        for (int i=1; i <= r ; i++)
        {
            for (int j=1 ; j <= c ; j++)
            {
                if(i==1 || j==1 || i==r || j==c)
                {
                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}