public class maxOf3numbers
{
    public static void main(String[] args)
    {
        int a=10, b=11, c=12;
        if(a>=b && a>=c)
            System.out.println(a);
        else if(b>=c)
            System.out.println(b);
        else
            System.out.println(c);
    }
}
