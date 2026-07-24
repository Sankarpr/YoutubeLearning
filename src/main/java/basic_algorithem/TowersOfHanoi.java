package basic_algorithem;

import java.util.Scanner;

public class TowersOfHanoi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char topeg='A';
        char frompef='B';
        char auxpeg='C';
        int n = sc.nextInt();
        System.out.println("Enter value: n");
        TowersHanoi(n,topeg,frompef,auxpeg);

    }
    public static void TowersHanoi(int n, char topeg, char frompef, char auxpeg)
    {
        if(n==1)
        {
            return;
        }
        TowersHanoi(n-1,frompef,auxpeg,topeg);
        System.out.println(frompef+" "+topeg);
        TowersHanoi(n-1,auxpeg,topeg,frompef);
    }
}
