import java.io.*;
import java.util.*;
public class DistanceColouring
{
    public static void main(String[] args) throws IOException
    {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in)) ;
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        int t=Integer.parseInt(br.readLine());
        while(t!=0)
        {
            String[] mANDnANDk=br.readLine().split(" ");
            int m=Integer.parseInt(mANDnANDk[0]);
            int n=Integer.parseInt(mANDnANDk[1]);
            int k=Integer.parseInt(mANDnANDk[2]);
            int totalCells=(m*n);
            int[][] arr=new int[m][n];
            if(k> Math.max(m-1, n-1))
            {
                bw.write(totalCells+"");
            }
            else if(k==1)
            {
                bw.write(1+"");
            }
            else{
                int colours=1, cells=0;
                for(int i=0; i<m && cells<totalCells; i++)
                {
                    for(int j=0; j<n && cells<totalCells; j++ ) {
                        int row=i, col=j;
                        //counting the number of cells possible with one colour and marking it
                        if(arr[row][col]==0) //it hasn't already been coloured
                        {
                            arr[row][col]=colours;
                            cells++;
                            //phele towards right (col+k) par saare mark karke ajaao
                            int r=row, c=col;
                            while(c+k<n)
                            {
                                c+=k;
                                arr[row][c]=colours;
                                cells++;
                            }
                            //marking downawards all the possible colours
                            while(r+k<m)
                            {
                                r+=k;
                                arr[r][col]=colours;
                                cells++;
                            }
                            //marking diagonally
                            while(row+k<m && col+k<n)
                            {
                                row+=k;
                                col+=k;
                                arr[row][col]=colours;
                                cells++;
                            }
                        }
                        //now change the colour
                        colours++;
                    }
                }
                colours--;
                bw.write(colours+"");
            }
            bw.newLine();
            bw.flush();
            t--;
        }
        bw.close();
    }
}


