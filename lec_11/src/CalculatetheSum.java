import java.util.*;
public class CalculatetheSum
{

    public static void main(String args[])
    {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] a=new int[n];
        for(int i=0; i<n; i++)
        {
            a[i]=ss.nextInt();
        }
        int q=ss.nextInt();
        for(int i=0; i<q; i++) {
            int b = ss.nextInt();
        }
        int sum=0;
        for(int i=0; i<n; i++)
        {
            sum=sum+a[i];
        }
        sum= (sum*(int)(Math.pow(2, q)))%1000000007;
        System.out.println(sum);

    }
}