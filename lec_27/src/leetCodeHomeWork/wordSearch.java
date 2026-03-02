package leetCodeHomeWork;
import java.util.*;
public class wordSearch
{
    public static boolean backtrack(char[][] bd, boolean[][] v,  String s, int idx, int cr, int cc)
    {
        if(cr<0 || cr>=bd.length || cc<0 || cc>=bd[0].length || v[cr][cc] || bd[cr][cc]!=s.charAt(idx))
            return false;
        if(idx==s.length()-1)
            return true;
        //the character matches but idx is still not equal to the last index of the string
        //mark the current cell as visited
        v[cr][cc]=true;

        //search  for answers
        boolean up=backtrack(bd, v, s,idx+1, cr-1, cc); //up
        boolean left=backtrack(bd, v, s, idx+1, cr, cc-1); //left
        boolean down=backtrack(bd, v, s,idx+1, cr+1, cc); //down
        boolean right=backtrack(bd, v, s,idx+1, cr, cc+1); //right

        if (up || left || down || right)
            return true;
        else
            v[cr][cc]=false;
        return false;

    }

    public static boolean findWord(char[][] bd, boolean[][] v,  String s)
    {
        for(int i=0; i<bd.length; i++)
        {
            for(int j=0; j< bd[0].length; j++)
            {
                if(bd[i][j]==s.charAt(0))
                {
                    if(s.length()==1)
                        return true;
                    v[i][j]=true; //mark visited
                    //call recursion to find the answer
                    //from all 4 directions

                    boolean up=backtrack(bd, v, s,1, i-1, j); //up
                    boolean left=backtrack(bd, v, s,1, i, j-1); //left
                    boolean down=backtrack(bd, v, s,1, i+1, j); //down
                    boolean right=backtrack(bd, v, s,1, i, j+1); //right
                    if(up || left || down || right)
                        return true;

                    v[i][j]=false; //the answer was not found from this string, try again
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);

        int m=ss.nextInt();
        int n=ss.nextInt();

        char[][] bd=new char[m][n];

        for(int i=0; i<m; i++)
        {
            String row=ss.next();
            for(int j=0; j<n; j++)
            {
                bd[i][j]=row.charAt(j);
            }
        }
        ss.nextLine();

        String s=ss.nextLine();

        boolean[][] v=new boolean[m][n];

        boolean ans=findWord(bd, v, s);

        System.out.println(ans);



    }
}
