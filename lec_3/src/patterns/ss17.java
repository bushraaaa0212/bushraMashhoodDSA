package patterns;

public class ss17 {
    public static void main(String[] args)
    {
        int n=7;
        int row=1, stars=(n/2);
        while(row<=n) {
            int i = 1;
            while (i <= n) {
                if (i <= stars || i >= (n - stars) + 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
                i++;
            }
            if (row <= n / 2) {
                stars--;
            } else {
                stars++;
            }
            row++;
            System.out.println();
        }
    }
}
