import java.util.*;
public class oddEvenInDelhi
{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int N=ss.nextInt();
        while(N!= 0)
        {
            int n=ss.nextInt();
            int sumodd=0, sumeven=0;
            while(n>0)
            {
                int a=n%10;
                if(a%2==0)//even digit
                {
                    sumeven+=a;
                }
                else{
                    sumodd+=a;
                }
                n/=10;
            }
            if(sumodd%3==0 || sumeven%4==0)
            {
                System.out.println("Yes");
            }
            else{
                System.out.println("No");
            }
            N--;
        }
    }

}
