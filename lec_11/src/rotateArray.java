import java.util.*;
public class rotateArray
{
    static Scanner ss=new Scanner(System.in);
    public static void input(int[] arr)
    {
        for(int i=0; i<arr.length; i++)
        {
            arr[i]= ss.nextInt();
        }
    }
    public static void display(int[] arr)
    {
        for(int i=0; i<arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
    public static void reversefromitoj(int[] arr, int i, int j)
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
    public static void main(String[] args) {
        int size=ss.nextInt();
        int[] arr=new int[size];
        input(arr);
        display(arr);
        System.out.println();
        int k=ss.nextInt();
        reversefromitoj(arr, 0, arr.length-k-1);
        reversefromitoj(arr, arr.length-k, arr.length-1);
        reversefromitoj(arr, 0, arr.length-1);
        display(arr);
    }
}
