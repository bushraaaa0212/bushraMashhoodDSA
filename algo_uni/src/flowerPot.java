import java.util.*;
public class flowerPot
{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int k=ss.nextInt();
        int[] arr=new int[n+2];
        int[] p=new int[n+2];
        for(int i=1; i<=k; i++)
        {
            int l=ss.nextInt();
            int r=ss.nextInt();
            arr[l]=1;
            arr[r+1]=-1;
        }

        p[0]=arr[0];
        for(int i=1; i<p.length; i++)
        {
            p[i]=p[i-1]+arr[i];
        }
        for(int i=0; i<p.length-1; i++)
            System.out.print(p[i]+" ");
    }
}
