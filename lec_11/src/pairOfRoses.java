import java.sql.SQLSyntaxErrorException;
import java.util.*;
public class pairOfRoses
{
    public static int[] pair(int[] arr, int t)
    {
        int[] ans= new int[2];
        int l=0;
        int r=arr.length-1;
        int minDifference=Integer.MAX_VALUE;
        while(l<r)
        {
            int sum=arr[l]+arr[r];
            if(sum==t && arr[r]-arr[l]<minDifference)
            {
                minDifference=arr[r]-arr[l];
                ans[0]= arr[l];
                ans[1]= arr[r];
                return ans;
            }
            else if(sum<t)
                l++;
            else
                r--;
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int t=ss.nextInt();
        while(t!=0)
        {
            int n=ss.nextInt();
            int[] roses=new int[n];
            for(int i=0; i<n; i++)
            {
                roses[i]=ss.nextInt();
            }
            int m=ss.nextInt();
            Arrays.sort(roses);
            int[] ans=pair(roses, m);
            System.out.println("Deepak should buy roses whose prices are "+ans[0]+" and "+ans[1]);
            ss.nextLine();
            t--;
        }
    }
}
