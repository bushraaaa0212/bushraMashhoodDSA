import java.util.*;
public class maximumSumPath{

    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int t=ss.nextInt();
        while(t!=0)
        {
            int n=ss.nextInt();
            int m=ss.nextInt();
            int[] arr1=new int[n];
            int[] arr2=new int[m];
            for(int i=0; i<n; i++)
            {
                arr1[i]=ss.nextInt();
            }
            for(int i=0; i<m; i++)
            {
                arr2[i]=ss.nextInt();
            }
            System.out.println(Maximum_Score(arr1, arr2));
            t--;
        }

    }

    public static int Maximum_Score(int[] arr1, int[] arr2) {
        long sum1 = 0, sum2 = 0, ans = 0;
        int i = 0, j = 0, p = 0, q = 0;
        int mod = 1000000007;
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                i++;
            } else if (arr1[i] > arr2[j]) {
                j++;
            } else {
                sum1 = sum_array(arr1, p, i);
                sum2 = sum_array(arr2, q, j);
                ans = (ans + (Math.max(sum2, sum1)) % mod) % mod;
                i++;
                j++;
                p = i;
                q = j;
            }

        }
        sum1 = sum_array(arr1, p, arr1.length - 1);
        sum2 = sum_array(arr2, q, arr2.length - 1);
        ans = (ans + (Math.max(sum2, sum1)) % mod) % mod;
        return (int) (ans);
    }

    public static long sum_array(int[] arr, int i, int j) {
        long sum = 0;
        for (int k = i; k <= j; k++) {
            sum += arr[k];
        }
        return sum;
    }
}
