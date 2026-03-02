import java.util.*;
public class nQueen
{
    public static List<String> display(boolean[][] bd)
    {
        List<String> ll=new ArrayList<>();
        System.out.println();
        for(int i=0; i<bd.length; i++)
        {
            String row="";
            for(int j=0; j<bd[0].length; j++)
            {
                if(bd[i][j]==true)
                    row+="q";
                else
                    row+=".";
            }
            ll.add(row);
        }
        return ll;
    }

    public static boolean isSafe(boolean[][] bd, int row, int col)
    {
        //upper part
        int r=row;
        while( r>=0)
        {
            if(bd[r][col])
                return false;
            r--;
        }

        //left upper diagonal
        r=row;
        int c=col;
        while(r>=0 && c>=0)
        {
            if(bd[r][c])
                return false;
            r--;
            c--;
        }

        //right upper diagonal
        r=row;
        c=col;
        while(r>=0 && c<bd[0].length)
        {
            if(bd[r][c])
                return false;
            r--;
            c++;
        }
        return true;
    }


    public static void placeQueens(boolean[][] board, int qpsf, int tq, List<List<String>> ans)
    {
        if(qpsf==tq)
        {
//            ans.add(new ArrayList<>(display(board));
            return;
        }

        for(int i=0; i<board[0].length; i++)
        {
            if(isSafe(board, qpsf, i))
            {
                board[qpsf][i]=true;
                placeQueens(board, qpsf+1, tq, ans);
                board[qpsf][i]=false;
            }
        }
    }

    public static void main(String[] args) {
       Scanner ss=new Scanner(System.in);
       int n=ss.nextInt();
       boolean[][] bd=new boolean[n][n];
       List<List<String>> ans=new ArrayList<>();
       placeQueens(bd, 0, n, ans );
    }
}
