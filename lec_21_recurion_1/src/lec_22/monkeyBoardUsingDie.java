package lec_22;

public class monkeyBoardUsingDie
{
    public static void allWays(int boardlength, int[] die, int sum, String ans)
    {
//        if(sum>boardlength)
//            return;
        if(sum==boardlength)
        {
            System.out.println(ans);
            return;
        }
        for(int i=0; i<die.length; i++)
        {
            if(sum+die[i]<=boardlength) //branch and bound
            {
                allWays(boardlength, die, sum+die[i], ans+die[i]+", ");
            }
        }
    }

    public static void main(String[] args) {
        int n=4;
        int[] die={1, 2, 3};
        allWays(4, die, 0, "");
    }
}
