import java.util.*;
public class bubble_sort
{
    public static void display(int[] arr)
    {
        for(int i=0; i<arr.length; i++)
        {
            System.out.print(arr[i]+" ");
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
        for(int i=0; i<arr.length-1; i++)
        {
            for(int j=1; j<=arr.length-i-1; j++)
            {
                if(arr[j-1]>arr[j]) {
                    int t = arr[j - 1];
                    arr[j - 1] = arr[j];
                    arr[j] = t;
                }
            }
        }
        display(arr);
    }
}
