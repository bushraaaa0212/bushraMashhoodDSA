package patterns;

public class ss20
{
    public static void main(String[] args)
    {
        int n = 9;
        int rows = 1, stars = 1, spaces = (n / 2);
        while (rows <= n) {
            int i = 1;
            while (i <= spaces) {
                System.out.print("  ");
                i++;
            }
            int j = 1;
            while (j <= stars) {
                if(j==1 || j==stars)
                {
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
                j++;
            }
            if (rows < (n / 2)) {
                stars += 2;
                spaces--;
            } else {
                stars -= 2;
                spaces++;
            }
            rows++;
            System.out.println();
        }
    }
}

