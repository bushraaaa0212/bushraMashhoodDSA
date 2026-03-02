package lec_22;

public class subsequence
{
    public static void skip2heads(int n, String ans)
    {
        if(n==0)
        {
            System.out.println(ans);
            return;
        }
        if(ans.isEmpty() || ans.charAt(ans.length()-1)!='H')
        {
          skip2heads(n-1, ans+"H");
        }
        skip2heads(n-1, ans+"T");
    }

    public static void cointoss(int n, String ans)
    {
        if(n==0)
        {
            System.out.println(ans);
            return;
        }
        cointoss(n-1, ans+"H");
        cointoss(n-1, ans+"T");
    }

    public static void ss(String s, String ans)
    {
        if(s.length()==0) {
            System.out.println(ans);
            return;
        }
        ss(s.substring(1), ans);
        ss(s.substring(1), ans+s.charAt(0));
    }
    public static void main(String[] args) {
        String x="abc";
//        ss(x, "");
//        cointoss(3, "");
        skip2heads(4, "");
    }
}
