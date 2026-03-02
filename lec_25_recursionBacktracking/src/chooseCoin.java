import java.util.*;
public class chooseCoin
{
    public static void answer(int[] coins, int amt, String ans)
    {
        if(amt==0)
        {
            System.out.println(ans);
            return;
        }
        for(int i=0; i<coins.length; i++)
        {
            if(amt>=coins[i])
            {
                amt-=coins[i];
                answer(coins, amt, ans+" "+coins[i]);
                amt+=coins[i];
            }
        }
    }

    public static void answerCombination(int[] coins, int amt, String ans, int idx)
    {
        if(amt==0)
        {
            System.out.println(ans);
            return;
        }
        for(int i=idx; i<coins.length; i++)
        {
            if(amt>=coins[i])
            {
                amt-=coins[i];
                answerCombination(coins, amt, ans+" "+coins[i], i);
                amt+=coins[i];
            }
        }
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int amt=ss.nextInt();
        int n= ss.nextInt();
        int[] coins=new int[n];
        for(int i=0; i<n; i++)
            coins[i]=ss.nextInt();

//        answer(coins, amt, "");
        answerCombination(coins, amt, "", 0);
    }
}
