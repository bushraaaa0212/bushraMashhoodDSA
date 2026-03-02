import java.util.*;
public class smartphoneGame{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int t=ss.nextInt();
        while(t!=0)
        {
            int m=ss.nextInt(); //max of aayush
            int n=ss.nextInt(); //max of harshit
            int i=1;
            while(m>=0 && n>=0)
            {
                if(i%2==0)
                {
                    n-=i;
                }
                else{
                    m-=i;
                }
                i++;
            }
            if(i%2==0)
            {
                System.out.println("Harshit");
            }
            else{
                System.out.println("Aayush");
            }
            t--;
        }
    }
}
