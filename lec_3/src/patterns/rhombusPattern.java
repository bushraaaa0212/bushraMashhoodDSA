package patterns;
import java.util.*;
public class rhombusPattern
{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int row=1;
        int spaces=n-1, stars=1;
        while(row<(n*2)){
            int i=1;
            while(i<=spaces)
            {
                System.out.print("  ");
                i++;
            }
            int j=1, x=row;
            while(j<=stars)
            {
                System.out.print(x+" ");
                if(j<=(stars/2))
                {
                    x++;
                }
                else{
                    x--;
                }
                j++;
            }
            if(row<n)
            {
                stars+=2;
                spaces--;
            }
            else{
                spaces++;
                stars-=2;
            }
            row++;
            System.out.println();
        }
    }
}
