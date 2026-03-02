package lec_22;
import java.util.*;
public class fibo
{
    public static int f(int n)
    {
        if(n==0 || n==1)
            return n;
      return f(n-1)+f(n-2);
    }
    public static void main(String[] args) {
        int n=5;
        System.out.println(f(n));
    }
}
