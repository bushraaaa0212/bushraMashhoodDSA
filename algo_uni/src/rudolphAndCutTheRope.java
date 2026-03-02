import java.util.*;
public class rudolphAndCutTheRope
{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int t=ss.nextInt();
        while(t!=0)
        {
            int n=ss.nextInt();
            int[] nailht=new int[n];
            int[] ropelnght=new int[n];
            int[] difference=new int[n];
            int c=0;
            for(int i=0; i<n; i++)
            {
                nailht[i]=ss.nextInt();
                ropelnght[i]=ss.nextInt();
                difference[i]=nailht[i]-ropelnght[i];
                if(difference[i]>0)
                    c++;
            }
            System.out.println(c);
            t--;
        }
    }
}
