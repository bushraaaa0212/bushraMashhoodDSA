package patterns;

public class ss4
{
    public static void main(String[] args) {
        int n = 5;
        int row = 1, star = 1, space = n - 1;
        while (row <= n) {
            int i = 1;
            //space loop
            while (i <= space) {
                System.out.print("  ");
                i++;
            }
            int j = 1;
            //star loop
            while (j <= star) {
                System.out.print("* ");
                j++;
            }
            //prep for next row
            star++;
            space--;
            row++;
            System.out.println();
        }
    }
}
