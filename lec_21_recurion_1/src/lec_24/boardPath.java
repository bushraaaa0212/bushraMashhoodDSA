package lec_24;
import java.util.*;
public class boardPath
{
    static List<String> ll=new ArrayList<>();
    public static int paths(int m, int n, int r, int c, String ans)
    {
        if(r>=m || c>=n)
            return 0;
        if(r==m-1 && c==n-1)
        {
            ll.add(ans);
            return 1;
        }
        int x=paths(m, n, r, c+1, ans+"H");
        int y=paths(m, n, r+1, c, ans+"V");
        return x+y;
    }
    public static void main(String[] args) {
        System.out.println(paths(3, 4, 0, 0, "")+"\n"+ll);
    }
}
