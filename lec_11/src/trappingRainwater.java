import java.util.*;
public class trappingRainwater
{
    public static int trappedWater(int[] height)
    {
        int[] arr=height;
        int n=arr.length;
        int water=0;
        //selfht=arr[i];
        //making the maxleft and maxright array
        int[] lmax=new int[n];
        //ist element ke liye toh wo hi uske left mein max hai
        lmax[0]=arr[0];
        for(int i=1; i<n; i++)
        {
            if(arr[i]>lmax[i-1])
            {
                lmax[i]=arr[i];
            }
            else{
                lmax[i]=lmax[i-1];
            }
        }
        int[] rmax=new int[n];
        //last element ke liye toh wo khud hi max hoga apne right most side pe
        rmax[n-1]=arr[n-1];
        for(int i=n-2; i>=0; i--)
        {
            if(arr[i]>rmax[i+1])
            {
                rmax[i]=arr[i];
            }
            else{
                rmax[i]=rmax[i+1];
            }
        }
        //calculating the volume of trapped water
        for(int i=0; i<n; i++)
        {
            int min=Math.min(lmax[i], rmax[i]);
            int waterOfithCell=min-arr[i];
            water+=waterOfithCell;
        }

        return water;
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++)
        {
            arr[i]=ss.nextInt();
        }
        System.out.println(trappedWater(arr));
    }
}
