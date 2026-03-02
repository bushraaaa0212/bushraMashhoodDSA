package patterns;

public class ss14
{
    public static void main(String[] args) {
            int n=5;
            int row=1, stars=1, space=n-1;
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
                    space--;
                    stars++;
                }
                else{
                    space++;
                    stars--;
                }
                row++;

                System.out.println();
            }
    }
}
