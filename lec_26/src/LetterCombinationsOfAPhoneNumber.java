import java.util.*;
public class LetterCombinationsOfAPhoneNumber
{
    public static String[] letters={"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
    public static List<String> ll=new ArrayList<>();

    public static void AllCombinations(String number, String ans, int start)
    {
        if(start>=number.length())
        {
            ll.add(ans);
            return;
        }
        char digit=number.charAt(start);
        String press=letters[digit-48];
        for(int i=0; i<press.length(); i++)
        {
            AllCombinations(number, ans+press.charAt(i), start+1);
        }

    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        String number=ss.nextLine();
        AllCombinations(number, "", 0);
        System.out.println(ll);

    }
}
