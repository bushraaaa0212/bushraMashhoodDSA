import java.util.*;
public class AlexGoesShopping
{
    public static int countItems(int[] arr, int a)
    {
        int c=0;
        for(int i=0; i<arr.length; i++)
        {
            if(a%arr[i]==0)
                c++;
        }
        return c;
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n ;i++)
            arr[i]=ss.nextInt();
        int q=ss.nextInt();
        while(q!=0)
        {
            int a=ss.nextInt();
            int k=ss.nextInt();
            //atleast k
            if(countItems(arr, a)>=k)
                System.out.println("YES");
            else
                System.out.println("NO");
            q--;
        }
    }
}
