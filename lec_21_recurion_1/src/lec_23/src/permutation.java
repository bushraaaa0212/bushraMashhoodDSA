import java.util.*;
public class permutation
{
    public static void permute(String s, String ans, List<String> ll)
    {
        if(s.isEmpty())
        {
            ll.add(ans);
            return;
        }
        for(int i=0; i<s.length(); i++)
        {
            char ch=s.charAt(i);
//            if(i!=s.length()-1)
                permute(s.substring(0, i)+s.substring(i+1), ans+ch, ll);
//            else
//                permute(s.substring(0, i), ans+ch, ll);
        }
    }

    public static void permuteUnique(String s, String ans, List<String> ll)
    {
        if(s.isEmpty())
        {
            ll.add(ans);
            return;
        }
        for(int i=0; i<s.length(); i++)
        {
            char ch=s.charAt(i);
            if(notPresent(ch, i+1, s))
             permuteUnique(s.substring(0, i)+s.substring(i+1), ans+ch, ll);
        }
    }

    public static boolean notPresent(char ch, int i, String s)
    {
        for(int idx=i; idx<s.length(); idx++)
        {
            if(ch==s.charAt(idx))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        List<String> ll=new ArrayList<>();
//        permute("abc", "", ll);
        permuteUnique("abca", "", ll);
        System.out.println(ll);

    }
}
