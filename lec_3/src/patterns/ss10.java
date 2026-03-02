package patterns;

public class ss10
{
    public static void main(String[] args) {
        int n=5;
        int row=1, star=(n*2)-1, space=0;
        while(row<=n)
        {
            int i=1;
            while(i<=space)
            {
                System.out.print("  ");
                i++;
            }
            int j=1;
            while(j<=star)
            {
                System.out.print("* ");
                j++;
            }
            star-=2;
            space++;
            row++;
            System.out.println();

        }
    }
}
