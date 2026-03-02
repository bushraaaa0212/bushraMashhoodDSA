import java.util.*;

public class generate_paranthesis
{
    static int count=0;
    public static void GP(int n, int o, int c, String ans, List<String> ll)
    {
        if(c>o || o>n)
            return;
        if(o==n && c==n)
        {
            ll.add(ans);
//            System.out.println(ans);
            count++;
            return;
        }
        GP(n, o+1, c, ans+"(", ll);
        //or make this call only when close+1 will be less than or equal to open
        GP(n, o, c+1, ans+")", ll);

    }

    public static int GP1(int n, int o, int c, String ans)
    {
        if(c>o || o>n)
            return 0;
        if(o==n && c==n)
        {
//            ll.add(ans);
//            System.out.println(ans);
//            count++;
            return 1;
        }
        int x = GP1(n, o+1, c, ans+"(");
        //or make this call only when close+1 will be less than or equal to open
       int y = GP1(n, o, c+1, ans+")");
       return x+y;
    }

    public static void main(String[] args)
    {
      List<String> ll=new ArrayList<>();
      GP(3, 0, 0, "", ll);
      System.out.println(ll);
      System.out.println(count);
      System.out.println(GP1(3, 0, 0, ""));

    }

}
