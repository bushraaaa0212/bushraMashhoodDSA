import java.util.*;
public class GCD_euclidean
{
    public static void main(String[] args)
    {
        Scanner ss=new Scanner(System.in);
        int a=ss.nextInt();
        int b=ss.nextInt();
        int r=0;
        int m=Math.max(a,b);
        int n=Math.min(a,b);
        while(n!=0)
        {
            r=m%n;
            m=n;
            n=r;
        }
        System.out.println(m);
        //LCM=product of two numbers divided by their GCD
        int lcm=(a*b)/m;
        System.out.println(lcm);
    }
}
