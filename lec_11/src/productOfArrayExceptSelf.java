import java.util.*;
public class productOfArrayExceptSelf
{
    public static int[] productExceptSelf(int[] arr)
    {
        int n=arr.length;
        int[] lproduct=new int[n];
        lproduct[0]=1;
        for(int i=1; i<n; i++)
        {
            lproduct[i]=lproduct[i-1]*arr[i-1];
        }
        int[] rproduct=new int[n];
        rproduct[n-1]=1;
        for(int i=n-2; i>=0; i--)
        {
            rproduct[i]=rproduct[i+1]*arr[i+1];
        }
        int[] answer=new int[n];
        for(int i =0; i<n; i++)
        {
            answer[i]=lproduct[i]*rproduct[i];
        }
        return answer;

    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++)
        {
            arr[i]=ss.nextInt();
        }
        arr=productExceptSelf(arr);
        for(int i=0; i<n; i++)
        {
            System.out.println(arr[i]);
        }
    }
}
