package patterns;

public class ss16
{
    public static void main(String[] args)
        {
            int n=5;
            int row=1, stars=n, space=(n*2)-2;
            while(row<(n*2))
            {
                int j=1;
                while(j<=space)
                {
                    System.out.print("  ");
                    j++;
                }
                int i=1;
                while(i<=stars)
                {
                    System.out.print("* ");
                    i++;
                }
                if(row<n)
                {
                    space-=2;
                    stars++;
                }
                else{
                    space+=2;
                    stars--;
                }
                row++;

                System.out.println();
            }
        }
}
