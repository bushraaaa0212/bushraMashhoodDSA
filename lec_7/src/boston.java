import java.util.*;
public class boston {
    public static int sumOfDigits(int n)
    {
        int sum=0;
        while(n>0)
        {
            int a=n%10;
            sum+=a;
            n/=10;
        }
        return sum;
    }
    public static int sumOfPrimeFactors(int n)
    {
        int i=2;
        int sum=0;
        while(i<=n)
        {
            if(n%i==0)
            {
                sum+=sumOfDigits(i);
                n/=i;
            }
            else{
                i++;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        if(sumOfDigits(n)==sumOfPrimeFactors(n))
        {
            System.out.println(1);
        }
        else{
            System.out.println(0);
        }

    }
}
