package patterns;

public class ss3
{
    public static void main(String[] args) {
        int n = 5;
        int row = 1, star = n;
        //control loop for the number of rows
        while (row <= n) {
            //every loop represents a task that is to be performed in a line
            int i = 1;
            //loop 1
            while (i <= star) {
                System.out.print("* ");
                i++;
            }
            //preparation for the next row
            row++;
            star--;
            System.out.println();
        }
    }
}
