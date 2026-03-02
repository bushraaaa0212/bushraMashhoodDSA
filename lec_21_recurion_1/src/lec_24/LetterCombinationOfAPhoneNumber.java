package lec_24;

public class LetterCombinationOfAPhoneNumber
{
    static String[] characters={"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
    public static void print(String ques, String ans)
    {
        if(ques.isEmpty()) {
            System.out.print(ans + " ");
            return;
        }
        char ch=ques.charAt(0);
        String press= characters[ch-48];
        for(int i=0; i<press.length(); i++)
            print(ques.substring(1), ans+press.charAt(i));
    }

    public static void main(String[] args) {
        String s="23";
       print(s, "");
    }
}
