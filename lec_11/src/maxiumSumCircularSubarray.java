import java.util.*;
public class maxiumSumCircularSubarray
{
    public static int kadanes(int[] arr)
    {
        int sum=0, ans=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++)
        {
            sum+=arr[i];
            ans=Math.max(sum, ans);
            if(sum<0)
            {
                sum=0;
            }
        }
        return ans;
    }
    public static int maxsum(int[] arr)
    {
        //when all the elements are negative only then can the kadanes for linear array return a negative value
        int linearSum=kadanes(arr);
        if(linearSum<0)
            return linearSum;
        int totalSum=0;
        for(int i=0; i<arr.length; i++)
        {
            totalSum+=arr[i];
            arr[i]=arr[i]*(-1);
        }
        int maximumSumOfnegativeParts=kadanes(arr);
        int circularSum=totalSum+maximumSumOfnegativeParts;
        return Math.max(circularSum, linearSum);
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] arr=new int[n];
        for (int i=0; i<n; i++)
            arr[i]=ss.nextInt();
        System.out.println(maxsum(arr));
    }
}
