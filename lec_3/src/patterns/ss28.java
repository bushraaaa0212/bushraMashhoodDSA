package patterns;

 public class ss28 {
    public static void main(String[] args)
        {
            int n=5;
            int row=1, spaces=n-1, stars=1;
            while(row<=n)
            {
                int i=1;
                while(i<=spaces)
                {
                    System.out.print("  ");
                    i++;
                }
                int j=1, x=row;
                while(j<=stars) {
                    System.out.print(x + "  ");
                    if (j <= (stars / 2)) {
                        x++;
                    } else {
                        x--;
                    }
                    j++;
                }

                stars+=2;
                spaces--;
                row++;
                System.out.println();
            }
        }
}
