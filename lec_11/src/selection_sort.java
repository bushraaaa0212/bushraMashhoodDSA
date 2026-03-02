import java.util.*;
public class selection_sort
{
    public static void display(int[] arr)
    {
        for(int i=0; i<arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
    public static int min_index_from_i(int[] arr, int i)
    {
        int mini=i;
        for(int j=i+1; j<arr.length; j++)
        {
            if(arr[j]<arr[mini])
            {
                mini=j;
            }
        }
        return mini;
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++)
        {
            arr[i]=ss.nextInt();
        }
        for(int i=0; i<arr.length-1; i++)
        {
            int idx=min_index_from_i(arr,i);
            //swap arr[i] and idx;
            int t=arr[i];
            arr[i]=arr[idx];
            arr[idx]=t;
        }
        display(arr);
    }
}

