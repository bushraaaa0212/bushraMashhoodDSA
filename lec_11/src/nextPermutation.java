import java.util.*;
public class nextPermutation
{
    public static void display(int[] arr)
    {
        System.out.println(Arrays.toString(arr));
    }
    public static void reverse(int[] arr, int i, int j)
    {
        while(i<j)
        {
            int t=arr[i];
            arr[i]=arr[j];
            arr[j]=t;
            i++;
            j--;
        }
    }
    public static void nextp(int[] arr)
    {
        int n=arr.length;
        int p=-1; //finding the index to swap
        for(int i=n-1; i>0; i--)
        {
            if(arr[i-1]<arr[i])
            {
                p=i-1;
                break;
            }
        }
        if(p==-1)
        {
            reverse(arr, p+1, n-1);
            display(arr);
            return;
        }
        int q=-1;
        for(int i=n-1; i>p; i--)
        {
            if(arr[i]>arr[p])
            {
                q=i;
                break;
            }
        }
        int t=arr[p];
        arr[p]=arr[q];
        arr[q]=t;
        reverse(arr, p+1, n-1);
        display(arr);
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n ; i++)
        {
            arr[i]=ss.nextInt();
        }
        nextp(arr);
    }

}
