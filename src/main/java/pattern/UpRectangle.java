package pattern;

import java.util.Scanner;

public class UpRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row=sc.nextInt();
        for(int i = 1;i<=row; i++)
        {
            for(int j=i; j<=(row+1)-1;j++)//j=1;j<=row+1-i;j++
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
