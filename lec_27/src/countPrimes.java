import java.util.*;
public class countPrimes
{
    public static int count(int n) {
        if (n <= 2) return 0;

        boolean[] isComposite = new boolean[n];
        int count = 0;

        for (int i = 2; i * i < n; i++) {
            if (!isComposite[i]) {
                // start from i*i
                for (int j = i * i; j < n; j += i) {
                    isComposite[j] = true;
                }
            }
        }

        for (int i = 2; i < n; i++) {
            if (!isComposite[i]) count++;
        }

        return count;
    }

    public static void main(String[] args)
    {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        if(n<2)
            return;
        int[] primes=new int[n];
        //0 represents prime, 1 represents composite
        primes[0]=primes[1]=1;
        for(int i=2; i*i< primes.length; i++)
        {
            if(primes[i]==0)
            {
                for(int j=2; i*j<primes.length; j++)
                    primes[i*j]=1;
            }
        }

        //counting the answer
        int c=0;
        for(int i=0; i< primes.length; i++)
        {
            if(primes[i]==0)
                c++;
        }
        System.out.println(c);
    }
}
