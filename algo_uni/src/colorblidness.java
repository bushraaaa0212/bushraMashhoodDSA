import java.util.*;
public class colorblidness
{
    public static boolean issame(String a, String b)
    {
        b=b.replaceAll("G", "B");
        a=a.replaceAll("G", "B");
        if(a.equals(b))
            return true;
        return false;
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int t=ss.nextInt();
        while(t!=0)
        {
            int n=ss.nextInt();
            ss.nextLine();
            String r1=ss.nextLine();
            String r2=ss.nextLine();
            if(issame(r1, r2))
                System.out.println("YES");
            else
                System.out.println("NO");
            t--;
        }
    }
}
