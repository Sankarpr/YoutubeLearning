package loops;

import basic_algorithem.SwitchCaseuse;

import java.util.Scanner;

public class ForLpSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int sum = 0;
        for(int i=0 ; i<=n ; i++)
        {
            sum=sum+i;
        }
        System.out.println(sum);
    }
}
