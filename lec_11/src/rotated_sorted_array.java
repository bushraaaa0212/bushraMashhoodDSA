import java.util.*;
public class rotated_sorted_array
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
            else if(arr[mid]>=arr[lo]) //upper part par mid lie karta hai
            {
                //now we will check ki ele kis line par lie karta hai
                if(ele<arr[mid] && ele>=arr[lo])
                {
                    hi=mid-1;
                }
                else{ //lower pe bhi ho sakta hai aur upper pe bhi
                    lo=mid+1;
                }

            }
            else{ //mid lies on the lower part
                if(ele<=arr[hi] && ele>arr[mid]) //elelment it definitely is on the lower part
                {
                    lo=mid+1;
                }
                else{
                    hi=mid-1;
                }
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
