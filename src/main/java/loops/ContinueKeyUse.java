package loops;

public class ContinueKeyUse {
    public static void demo()
    {
        for(int i=1;i<=50;i++)
        {
            if (i%3==0)
            {
                continue;
            }
            System.out.println(i);
        }
    }
    public static void main(String[] args) {
        ContinueKeyUse.demo();
        int num=1;
        while(num<=50)
        {
            if(num%3==0)
            {
                num ++;
                continue;
            }
            System.out.println(num);
            num++;
        }
    }
}
//for loop logic
