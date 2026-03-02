package patterns;

import java.util.*;
public class arrowNumber
{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int row=1, spaces=n-1, stars=1, d=1;
        while(row<=n)
        {
            //spaces
            int j=1;
            while(j<=spaces)
            {
                System.out.print("\t");
                j++;
            }
            int i=1;
            while(i<=stars)
            {
                if(row<=(n/2 +1) && i<=row)
                {
                    System.out.print(d-i+1+"\t");
                }
                else if(row<=(n/2 +1) && i>(stars-row))
                {
                    System.out.print(d-(stars-i)+"\t");
                }
                else if(row>n/2 && i<=(n+1)-row)
                {
                    System.out.print(d-i+1+"\t");
                }
                else if(row>n/2 && i>stars-((n+1)-row))
                {
                    System.out.print(d-(stars-i)+"\t");
                }
                else{
                    System.out.print("\t");
                }
                i++;
            }
            if(row<=(n/2))
            {
                d++;
                spaces-=2;
                stars+=4;
            }
            else{
                d--;
                spaces+=2;
                stars-=4;
            }
            row++;
            System.out.println();
        }

    }
}
