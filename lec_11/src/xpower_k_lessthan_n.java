import java.util.*;
public class xpower_k_lessthan_n
{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int k=ss.nextInt();
        int n=ss.nextInt();
        int lo=1, hi=n;
        int mid=1;
        while(lo<=hi)
        {
            mid=(lo+hi)/2;
            if(Math.pow(mid, k)<=n)
            {
                lo=mid+1;
            }
            else{
                hi=mid-1;
            }
        }
        System.out.println(mid);
    }
}
