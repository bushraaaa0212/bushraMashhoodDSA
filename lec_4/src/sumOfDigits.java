import java.util.*;
public class sumOfDigits {
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int sum=0;
        while(n!=0)
        {
            int a=n%10;
            sum+=a;
            n/=10;
        }
        System.out.println(sum);
    }
}
