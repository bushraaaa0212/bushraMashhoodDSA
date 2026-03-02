import java.util.*;
public class printSeries
{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        //first n1 terms of the series 3n+2 which are not multiples of n2
        int n1=ss.nextInt();
        int n2=ss.nextInt();
        int c=1; //represents the number of terms in the series
        int i=1; //to calculate each term in the series
        while(c<=n1)
        {
            int term=3*i +2;
            if(term%n2 != 0)//it is a part of the series
            {
                System.out.println(term);
                c++; //only then will the term be counted
            }
            i++;
        }
    }
}
