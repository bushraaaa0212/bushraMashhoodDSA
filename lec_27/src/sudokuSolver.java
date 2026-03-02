public class sudokuSolver
{
    public static boolean solve(int[][] grid, int cr, int cc)
    {
        if(cc==9)
        {
            cr++;
            cc=0;
        }

        if(cr==9) {
            //matlab answer mil chuka hai
            return true;
        }

        if(grid[cr][cc]!=0)
            return solve(grid, cr, cc+1);

        for(int val=1; val<=9; val++)
        {
            if(isSafe(grid, cr, cc, val))
            {
                grid[cr][cc]=val;
                boolean ans=solve(grid, cr, cc+1);

                if(ans)
                    return true;

                grid[cr][cc]=0; //backtrack
                //we did not find the answer because of this number
                //try the next number
            }
        }

        return false;
    }

    public static boolean isSafe(int[][] grid, int cr, int cc, int val)
    {
        //check for row
        for(int i=0; i<9; i++)
            if(grid[cr][i]==val)
                return false;

        //check for column
        for(int i=0; i<9; i++)
            if(grid[i][cc]==val)
                return false;

        //check for 3*3 matrix
        int r= cr-(cr%3);
        int c= cc-(cc%3);

        for(int i=r; i<r+3; i++)
            for(int j=c; j<c+3; j++)
                if(grid[i][j]==val)
                    return false;

        //it is safe to put that value there
        return true;
    }


    public static void main(String[] args)
    {
        int[][] grid = { { 3, 0, 6, 5, 0, 8, 4, 0, 0 }, { 5, 2, 0, 0, 0, 0, 0, 0, 0 }, { 0, 8, 7, 0, 0, 0, 0, 3, 1 },
                { 0, 0, 3, 0, 1, 0, 0, 8, 0 }, { 9, 0, 0, 8, 6, 3, 0, 0, 5 }, { 0, 5, 0, 0, 9, 0, 6, 0, 0 },
                { 1, 3, 0, 0, 0, 0, 2, 5, 0 }, { 0, 0, 0, 0, 0, 0, 0, 7, 4 }, { 0, 0, 5, 2, 0, 6, 3, 0, 0 } };

        solve(grid, 0, 0);
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }

//        char ch = (char)(1+48);
//        System.out.println(ch);
//
//        int i= '1';
//        System.out.println(i);


    }
}
