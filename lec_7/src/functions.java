import java.util.*;
public class functions
{
    public static int count_digits(int n)
    {
        int c=0;
        while(n>0){
            c++;
            n/=10;
        }
        return c;
    }
    public static boolean isArmstrong(int n)
    {
        int c=count_digits(n);
        int n1=n;
        int sum=0;
        while(n>0)
        {
            int a=n%10;
            sum+=(int) Math.pow(a, c); //Math.pow returns a double value, therfore it has to be type casted into int
            n/=10;
        }
        return (sum==n1);
    }
    public static void main(String[] args)
    {
        //armstrong number
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        System.out.println(isArmstrong(n));
    }
}
