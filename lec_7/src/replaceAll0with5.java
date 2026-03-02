import java.util.*;
public class replaceAll0with5
{
    public static void main(String[] args)
    {
        Scanner ss=new Scanner(System.in);
        //we will have to take input in String because 0000 is read as 0 otherwise
        String num=ss.nextLine();
        long n=Long.parseLong(num);
        int i=0; //to track digits
        long newn=0;
        if(n==0)
        {
            //we will have to check ki kitne zeros hain uss number mein, even though it represents zero
            int zeronum=0;
            for(int j=0; j<num.length(); j++)
            {
                zeronum=zeronum*10 +5;
            }
            System.out.println(zeronum);
            return;
        }
        while(n>0)
        {
            long a=n%10;
            if(a==0)
            {
                newn+=(long)Math.pow(10, i)*5;
            }
            else{
                newn+=(long)Math.pow(10, i)*a;
            }
            i++;
            n/=10;
        }
        System.out.println(newn);

    }

}
