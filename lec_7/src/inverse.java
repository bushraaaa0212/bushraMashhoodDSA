import java.util.*;

public class inverse
{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int i=1; //represents position of the current digits
        int inversnum=0;
        while(n>0)
        {
            int a=n%10; //extracting a digit
            inversnum+=(int)(i*Math.pow(10, a-1));
            n/=10;
            i++;
        }
        System.out.println(inversnum);
    }

}
