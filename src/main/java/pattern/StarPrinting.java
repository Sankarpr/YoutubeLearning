package pattern;

import java.util.Scanner;

public class StarPrinting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter row values: ");
        int r= sc.nextInt();
        System.out.println("Enter column values: ");
        int c= sc.nextInt();
        for(int i=1; i<=r; i++)
        {
            for (int j = 1; j<=c; j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
