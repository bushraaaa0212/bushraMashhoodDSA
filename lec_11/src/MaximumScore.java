import java.util.*;
public class MaximumScore
{
    public static long sumofarr(int[] arr, int i, int j)
    {
        long sum=0;
        for(int k=i; k<j+1; k++)
            sum+=arr[k];
        return sum;
    }
    public static int getScore(int[] arr1, int[] arr2)
    {
        long sum1=0, sum2=0, ans=0;
        int mod=1000000007;
        int i=0, j=0, p=0, q=0;
        while(i<arr1.length && j<arr2.length) {
            if (arr1[i] < arr2[j])
                i++;
            else if (arr2[j] < arr1[i])
                j++;
            else {
                sum1 = sumofarr(arr1, p, i);
                sum2 = sumofarr(arr2, q, j);
                ans = (ans + (Math.max(sum1, sum2)) % mod) % mod;
                i++;
                j++;
                p = i;
                q = j;
            }
        }
            sum1=sumofarr(arr1, p, arr1.length-1);
            sum2=sumofarr(arr2, q, arr2.length-1);
            ans=(ans+(Math.max(sum1, sum2))%mod)%mod;
            return (int)ans;
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int m=ss.nextInt();
        int[] arr1=new int[m];
        for(int i=0; i<m; i++)
            arr1[i]=ss.nextInt();
        int n=ss.nextInt();
        int[] arr2=new int[n];
        for(int i=0; i<n; i++)
            arr2[i]=ss.nextInt();

        System.out.println(getScore(arr1, arr2));
    }
}
