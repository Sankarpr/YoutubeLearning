package loops;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        //using for loop
        //for (; n > 0; n = n / 10) {
          //  int rem = n % 10;
        while(n>0)
        {
            int rem=n%10; //another way int ans=0;, ans=ans*10+n%10;, n/=10;
            System.out.print(rem);
            n=n/10;
        }
    }
}
