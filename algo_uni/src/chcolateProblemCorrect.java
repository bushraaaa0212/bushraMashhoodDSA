import java.util.*;
public class chcolateProblemCorrect
{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt(); //length of the string
        int q=ss.nextInt(); //number of queries
        ss.nextLine();
        String s=ss.nextLine(); //string

        int[][] f=new int[26][s.length()];
        f[s.charAt(0)-97][0]=1;
        //filling in the prefix sum array, or frequency array for each of the 26 letters in lowercase
        for(int i=0; i<26; i++)
        {
            for(int j=1; j<s.length(); j++)
            {
                if(s.charAt(j)==i+97)
                {
                  f[i][j]=f[i][j-1]+1;
                }
                else{
                    f[i][j]=f[i][j-1];
                }
            }
        }





    }
}
