import java.util.*;
public class palindromicSubstring
{
    public static int count(String s)
    {
        int odd=0, even=0;

        //count for odd length palindromes using the
        //axis-orbit or two pointer logic
        for(int i=0; i<s.length(); i++)
        {
            for(int j=0; i-j>=0 && i+j<=s.length()-1; j++)
            {
                if(s.charAt(i-j)==s.charAt(i+j))
                    odd++;
                else
                    break;
            }
        }

        for(double i=0.5; i<s.length(); i++)
        {
            for(double j=0.5; i-j>=0 && i+j<=s.length()-1; j++)
            {
                if( s.charAt((int) (i-j)) == s.charAt((int) (i+j)) )
                    even++;
                else
                    break;
            }
        }

        return odd+even;
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        String s=ss.nextLine();

        System.out.println(count(s));

    }
}
