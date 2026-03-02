package patterns;
import java.util.*;
public class invertedHourglass {
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();//5
        int row=1, spaces=n-1, stars=n*2 +1; //11
        while(row<=n*2 +1)//11
        {
            int i=1, x=n, y=Math.abs(n-(row-1));
            if(row==n+1)
                y=1;
            while(i<=stars)
            {
                if(row<=n+1 && i<=row)
                {
                    System.out.print(x+"\t");
                    x--;
                }
                else if(row<=n+1 && i>=stars-row+1)
                {
                    System.out.print(y+"\t");
                    y++;
                }
                else if(row>n+1 && i<=stars-row+1)
                {
                    System.out.print(x+"\t");
                    x--;
                }
                else if(row>n+1 && i>=row)
                {
                    System.out.print(y+"\t");
                    y++;
                }
                else{
                    System.out.print("\t");
                }
                i++;
            }
            row++;
            System.out.println();
        }
    }
}
