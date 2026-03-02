package patterns;

import java.util.Optional;

public class ss1
{
    public static void main(String[] args) {
        int n=5;
        int row=1, star=n;
        while(row<=n)
        {
            int i=1;
            while(i<=star)
            {
                System.out.print("* ");
                i++;
            }
            row++;
            System.out.println();
        }
    }
}
