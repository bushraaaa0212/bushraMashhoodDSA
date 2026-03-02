import java.util.*;
public class chewbacca
{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        long n=ss.nextLong(); //n<=10 power 18
        long cn=0;
        int i=0;
        //i is to track the ith digit and to raise to 10 power
        while(n>9) //n has only 1 digit left
        {
            long a=n%10;
            if(9-a < a){
                cn+= (long)Math.pow(10, i)*(9-a);
            }
            else{
                cn+=(long)Math.pow(10, i)*a;
            }
            i++;
            n/=10;
        }
        if(n!=9 && 9-n< n)
        {
            cn+= (long)Math.pow(10, i)*(9-n);
        }
        else{
            cn+= (long)Math.pow(10, i)*(n);
        }
        System.out.println(cn);
    }

}
