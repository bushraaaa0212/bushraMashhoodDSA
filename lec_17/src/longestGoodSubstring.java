import java.util.*;
public class longestGoodSubstring
{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        String s=ss.nextLine();
        String v="aeiouAEIOU";
        int ans=-1;
        int sum=0;//a vowel will increase its length by 1 and jaise hi consonent aayega substring will start again
        for(int i=0; i<s.length(); i++)
        {
            char ch=s.charAt(i);
            if(v.indexOf(ch)!=-1)//that character is a vowel;
            {
                sum+=1;
            }
            else{
                ans=Math.max(sum, ans);
                sum=0;
            }
        }
    }
}
