public class apower_n
{
    public static void main(String[] args) {
        int a=4, n=3;
        System.out.println(pow(a, n));
    }
    public static int pow(int a, int n)
    {
        if(n==1)
            return a;
        int prev=pow(a, n-1);
        return a*prev;
    }
}
