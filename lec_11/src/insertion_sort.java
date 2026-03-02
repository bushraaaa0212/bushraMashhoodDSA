import java.util.*;
public class insertion_sort
{
    public static void display(int[] arr)
    {
        for(int i=0; i<arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
    public static void insert_ith_into_sorted(int[] arr, int i)
    {
        for(int j=i-1; j>=0; j--)
        {
            if(arr[j+1]<arr[j])
            {
                int t=arr[j+1];
                arr[j+1]=arr[j];
                arr[j]=t;
            }
            else{
                break;
            }
            //the index at which the sorted element comes is j+1;
        }
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++)
        {
            arr[i]=ss.nextInt();
        }
        //i starts from 1 because 0th element is always sorted
        for(int i=1; i<arr.length; i++)
        {
            insert_ith_into_sorted(arr, i);
        }
        display(arr);
    }
}

