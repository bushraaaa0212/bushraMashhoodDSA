import java.util.*;
public class reverseNumber{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int newn=0;
        int c=0;
        while(n!=0)
        {
            int a=n%10;
            newn=(newn*10)+a;
            n/=10;
            c++;
        }
        System.out.println(newn);
        System.out.println("the number of digits in the number are: "+c);

    }
}
