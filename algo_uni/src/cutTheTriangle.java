import java.util.*;
public class cutTheTriangle
{
    public static boolean ispossible(int[] arr)
    {
        for(int k=0; k<3; k++)
        {
            double sum;
            double avg;
            if(k!=2)
            {
               sum=arr[k]+arr[k+1];
//                System.out.println((double)arr[k]+" "+(double)arr[k+1]);
            }
            else{
                sum=arr[k]+arr[0];
//                System.out.println((double)arr[k]+" "+(double)arr[0]);
            }
            avg=sum/2;
//            System.out.println(avg);
            if(avg==(double)arr[k]) //avg of 2 numbers can only be equal to one number when the two are same
                return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int t=ss.nextInt();
        while(t!=0)
        {
            int[] abscissa=new int[3];
            int[] ordinates=new int[3];
            for(int i=0; i<3; i++)
            {
                abscissa[i]=ss.nextInt();
                ordinates[i]=ss.nextInt();
            }
            //lines are only possible when in eiter triplets, no two elements are same
            if(ispossible(abscissa) || ispossible(ordinates))
                System.out.println("YES");
            else{
                System.out.println("NO");
            }
            t--;
        }
    }
}
