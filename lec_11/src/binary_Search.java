import java.util.*;
public class binary_Search
{
    public static int bsearch(int[] arr,int ele, int lo, int hi)
    {

        while(lo<=hi)
        {
            int mid=(lo+hi)/2;
            if(ele==arr[mid])
            {
                return mid;
            }
            else if(ele<arr[mid])
            {
                hi=mid-1;
            }
            else{
                lo=mid+1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<arr.length; i++)
        {
            arr[i]=ss.nextInt();
        }
        int ele=ss.nextInt();
        System.out.println(bsearch(arr, ele, 0, arr.length-1));

    }
}
