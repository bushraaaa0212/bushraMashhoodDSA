import java.util.*;
public class RatVhasesItsCheese
{

    public static void display(int[][] ans)
    {
        System.out.println();
        for(int i=0; i<ans.length; i++) {
            for (int j = 0; j < ans[0].length; j++)
                System.out.print(ans[i][j]);
            System.out.println();
        }
    }

    public static boolean f=false;
    public static int[] dr={-1, 0, 1, 0};
    public static int[] dc={0, -1, 0, 1};


    public static void findPath(char[][] maze, int[][] ans, int cr, int cc )
    {
        //checking boundary conditions
        //checking that we do not visit a blocked position
        //checking that we do not enter a loop, we do not enter a position that is already a part of the current path
        if(cr<0 || cr>=maze.length || cc<0 || cc>=maze[0].length || maze[cr][cc]=='X')
            return;


        maze[cr][cc]='X';
        ans[cr][cc]=1;

        //we have reached the end and a unique path exists
        if(cr==maze.length-1 && cc==maze[0].length-1)
        {
            f=true;
           display(ans);
           //had the answer not been unique, we would have explored more paths:
            // by unblocking the last cell when the answer has been found
//             maze[cr][cc] = 'O';
//             ans[cr][cc] = 0;

           return;
        }


        //we are checking if it was safe to move to that cell after going to that cell
        for(int i=0; i<dr.length; i++)
        {
            findPath(maze, ans, cr+dr[i], cc+dc[i]);
        }
//        findPath(maze, ans, cr-1, cc);//up
//        findPath(maze, ans, cr, cc-1); //left
//        findPath(maze, ans, cr+1, cc); //down
//        findPath(maze, ans, cr, cc+1); //right

        maze[cr][cc]='O';
        ans[cr][cc]=0;

    }

    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);

        int m=ss.nextInt();
        int n=ss.nextInt();

        char[][] maze=new char[m][n];
        for(int i=0; i<m; i++)
        {
            String row=ss.next();
            for(int j=0; j<n; j++)
                maze[i][j]=row.charAt(j);
        }

        int[][] ans=new int[m][n];//stores 1s in the path of the rat
        findPath(maze, ans, 0, 0);
        if(!f)
            System.out.println("no path found");

    }
}
