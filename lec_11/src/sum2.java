import java.util.*;
public class sum2
{
    public static void pairs(int [] arr, int t)
    {
        int n=arr.length;
        int left=0;
        int right=n-1;
        while(left<right)
        {
            int sum=arr[left]+arr[right];
            if(sum==t)
            {
                System.out.println(arr[left]+" and "+arr[right]);
                left++;
                right--;
            }
            else if(sum<t)
                left++;
            else
                right--;
        }
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++)
            arr[i]= ss.nextInt();

        int t=ss.nextInt();
        Arrays.sort(arr);
        pairs(arr, t);
    }
}
