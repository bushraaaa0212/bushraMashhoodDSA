import java.util.*;
public class primeSquares
{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int t=ss.nextInt();
        while(t!=0)
        {
            int n=ss.nextInt();
            int[] arr=new int[n];
            arr[0]=1;
            arr[1]=1;
            //printing the first row
            for(int i=0; i<n; i++)
            {
                System.out.print(arr[i]+" ");
            }
            System.out.println();
            //printing the same array
            //for the number of column
            for(int i=1; i<n; i++)
            {
                //arr=[1, 1, 0, 0] for n=4
                int j=n-i;
                for(int k=0; k<n; k++)
                {
                    int idx=j%n;
                    System.out.print(arr[idx]+" ");
                    j++;
                }
                System.out.println();
            }

            t--;
        }
    }
}
