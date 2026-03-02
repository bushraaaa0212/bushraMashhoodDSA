package patterns;

public class ss8
{
    public static void main(String[] args) {
        int n=5;
        int row=1, star=1;
        while(row<=n)
        {
            int i=1;
            while(i<=n)
            {
                if(i==star || i==(n-star+1))
                {
                    //print a star
                    System.out.print("* ");
                }
                else{
                System.out.print("  ");
                }
                i++;
            }
            star++;
            row++;
            System.out.println();
        }
    }
}
