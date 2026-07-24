package loops;

public class CountDigits {
    public static void main(String[] args) {
        int count  = 0;
        int num = 12345;

        //using for loop
        /*for (int temp = num; temp > 0; temp /= 10) {
            count++;
        }
        */
        while(num>0)
        {
            num=num/10;
            count++;
        }
        System.out.println(count);

    }
}
