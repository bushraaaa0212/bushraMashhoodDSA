import java.util.*;
public class recursive_inverse_of_array
{
    public static void display(int[] arr)
    {
        for(int i=0; i<arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
    }

    public static void recursive_inverse(int[] arr, int n,  int i)
    {
        if(i>=n)
            return;
        int originalValue=arr[i]%n;
        //encoding
        arr[originalValue]+=(i%n)*n; //waise toh i hamesha less than n hi hoga par for safety purpose
        recursive_inverse(arr, n, i+1);

    }

    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++)
        {
            arr[i]=ss.nextInt();
        }
        int[] visited =new int[n];
        recursive_inverse(arr, n, 0);
        //decoding
        for(int i=0; i<n; i++)
            arr[i]/=n;
        display(arr);

    }
}
