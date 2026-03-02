import java.util.*;
public class nQueenLeetcode
{
    public static List<List<String>> ans= new ArrayList<>();

    public static void placeQueens(char[][] board, int qpsf, int tq, boolean[] col, boolean[] ldiag, boolean[] rdiag)
    {
        if(qpsf==tq)
        {
            List<String> ll =new ArrayList<>();
//           //the current board has the answer now
            // we have to add each row of the current board in ll
            // and then add a copy of ll into ans
            for (char[] row : board) {
                ll.add(new String(row));
            }

            ans.add(new ArrayList<>(ll));

            return;
        }

        for(int i=0; i<board[0].length; i++) //i represents column
        {
            if(col[i] || ldiag[i-qpsf+ board.length-1] || rdiag[qpsf+i])
                continue;

            //place queen
            col[i]= ldiag[i-qpsf+ board.length-1] =rdiag[qpsf+i]= true;
            board[qpsf][i]='Q';

            placeQueens(board, qpsf+1, tq, col, ldiag, rdiag);

            //backtrack
            board[qpsf][i]='.';
            col[i]= ldiag[i-qpsf+ board.length-1] =rdiag[qpsf+i]= false;
        }
    }

    public static void main(String[] args) {

        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        char[][] bd=new char[n][n]; //n*n

        //all cells are empty as of now
        for (char[] row : bd) {
            Arrays.fill(row, '.');
        }

        boolean[] col=new boolean[n];
        boolean[] ldiag=new boolean[2*n-1];
        boolean[] rdiag=new boolean[2*n-1];

        placeQueens(bd, 0, n, col, ldiag, rdiag);
        System.out.println(ans);
    }
}
