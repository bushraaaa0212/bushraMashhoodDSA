package patterns;

public class ss7
{
    public static void main(String[] args)
    {
        int n=5;
        int row=1, star=n;
        while(row<=n)
        {
            int i=1;
            while(i<=star)
            {
                if(row==1 || row==n)
                    System.out.print("* ");
                else
                {
                    if(i==1 || i==n)
                        System.out.print("* ");
                    else
                        System.out.print("  ");
                }
                i++;
            }
            row++;
            System.out.println();
        }

    }
}
