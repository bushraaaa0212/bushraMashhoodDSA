package leetCodeHomeWork;
import java.util.*;
public class countGoodNumbers
{
    public static final long mod=1000000007;

    public static long power(long base, long exp)
    {
        long ans=1;

        while(exp>0)
        {
            if(exp%2==1)//exp is oddd
            {
                ans= (ans*base) % mod;
            }
             base= (base*base)% mod;
            exp/=2;
        }

        return ans;
    }


    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        long n=ss.nextLong();

        long even=0, odd=0;

        if(n%2==0) even=n/2;
        else even=(n/2) +1;

        odd=n/2;

        long evenWays= power(5, even);
        long oddWays= power(4, odd);

        long ans=(evenWays*oddWays) %mod;

        System.out.println((int) ans);



    }

}
