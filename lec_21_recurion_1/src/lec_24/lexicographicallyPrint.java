package lec_24;

public class lexicographicallyPrint
{
    public static void print(int curr, int n)
    {
        if(curr>n)
            return;
        System.out.println(curr);

        int i=0;
        if(curr==0)
            i=1;
        for(; i<=9; i++)
        {
            print(curr*10+i, n);
        }
    }
    public static void main(String[] args) {
       print(0, 100);
    }
}
