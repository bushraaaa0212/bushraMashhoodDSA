package patterns;

public class ss21
{
    public static void main(String[] args) {
        int n=5;
        int rows=1, stars=n;
        while(rows<=n)
        {
            int i=1;
            while(i<(n*2))
            {
                if(i<=stars || i>=((n*2)-stars))
                {
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
            }
                i++;
            }
            stars--;
            rows++;
            System.out.println();
        }
    }
}
