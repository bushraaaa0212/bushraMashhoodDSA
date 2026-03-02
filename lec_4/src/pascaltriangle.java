import javax.print.StreamPrintService;
import java.util.*;
public class pascaltriangle {
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int row=0, stars=1;
        while(row<n)
        {
            int i=0, ncr=1;
            while(i<stars)
            {
                System.out.print(ncr+" ");
                ncr=(ncr*(row-i))/(i+1);
                i++;
            }
            row++;
            stars++;
            System.out.println();
        }
    }
}
