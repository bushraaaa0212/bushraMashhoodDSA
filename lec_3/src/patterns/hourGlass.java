package patterns;
import java.util.*;
public class hourGlass
{
    public static void main(String[] args)
    {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int row=1, stars=n*2 +1, spaces=0, x=n;
        while (row<= n*2 +1)
        {
            int k=1;
            while(k<=spaces)
            {
                System.out.print("\t");
                k++;
            }
            int i=1, j=x;
            while(i<=stars)
            {
                System.out.print(j+"\t");
                if(i<=x)
                {
                    j--;
                }
                else{
                    j++;
                }
                i++;
            }
            if(row<=n)
            {
                spaces++;
                x--;
                stars-=2;
            }
            else{
                spaces--;
                x++;
                stars+=2;
            }
            row++;
            System.out.println();
    }


    }
}
