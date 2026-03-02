import java.util.*;
public class PlaceQueenOnBoard
{
    public static void Permutation(boolean[] bd, int tq, String ans, int qpsf, int idx)
    {
        if(qpsf==tq)
        {
            System.out.println(ans);
            return;
        }
        for(int i=idx; i<bd.length; i++)
        {
            if(bd[i]==false)
            {
                bd[i]=true;
                Permutation(bd, tq, ans+"b"+i+"q"+qpsf, qpsf+1, i+1);
                bd[i]=false;
            }
        }
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int tq=ss.nextInt();
        int n=ss.nextInt();
        boolean[] bd=new boolean[n];
        Permutation(bd, tq, "", 0, 0);
    }
}
