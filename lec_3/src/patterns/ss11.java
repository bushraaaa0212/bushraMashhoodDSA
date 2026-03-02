package patterns;

public class ss11
{
    public static void main(String[] args)
    {
        int n = 5;
        int row = 1, star = 1, space = n - 1;
        while (row <= n) {
            //space
            int i = 1;
            while (i <= space) {
                System.out.print("  ");
                i++;
            }
            //star
            int j = 1;
            while (j <= star) {
                if(j%2==0)
                {
                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
                j++;
            }
            //prep for next row
            space--;
            star += 2;
            row++;
            System.out.println();
        }
    }

}
