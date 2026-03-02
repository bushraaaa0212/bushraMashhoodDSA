package patterns;

public class ss13
{
    public static void main(String[] args) {
        int n=5;
        int row=1, stars=1;
        while(row<(n*2))
        {
         int i=1;
         while(i<=stars)
         {
             System.out.print("*    ");
             i++;
         }
         if(row<n)
         {
             stars++;
         }
         else{
             stars--;
         }
         row++;

         System.out.println();
        }
    }
}
