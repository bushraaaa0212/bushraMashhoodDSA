import java.util.*;
public class upscaling {
    public static void printpattern(int n) {
        int row=1, col=1; //indiacte when to switch between # and .
        for(int i=0; i<2*n; i++) {
            col=1;
            for(int j=0; j<2*n; j++) {
                if(row%2!=0) {
                    if(col%2!=0)
                        System.out.print("#");
                    else
                        System.out.print(".");
                }
                else{
                    if(col%2!=0)
                        System.out.print(".");
                    else
                        System.out.print("#");
                }
                if(j%2!=0)
                    col++;
            }
            System.out.println();
            if(i%2!=0)
                row++;
        }
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int t=ss.nextInt();
        while(t!=0)
        {
            int n=ss.nextInt();
            printpattern(n);
            t--;
        }
    }
}
