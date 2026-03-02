import java.io.*;
public class StandardMatrixSearch
{
    public static int[] search(int[][] arr, int ele) {
        int[] ans = {0, arr[0].length - 1};
        int col = arr[0].length - 1;
        int row = 0;
        while (col >= 0 && row < arr.length)
        {
            if (arr[row][col] == ele)
            {
                ans[0]=row;
                ans[1]=col;
                return ans;
            } else if (arr[row][col] > ele) {
                col -= 1;
            } else {
                row += 1;
            }
        }
        return ans;
    }
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        String[] nmq=br.readLine().split(" ");
        int n=Integer.parseInt(nmq[0]);
        int m=Integer.parseInt(nmq[1]);
        int q=Integer.parseInt(nmq[2]);
        int[][] arr=new int[n][m];
        for(int i=0; i<n; i++) {
            String[] row=br.readLine().split(" ");
            for (int j = 0; j < m; j++)
                arr[i][j] = Integer.parseInt(row[j]);
        }
        String[] qu=br.readLine().split(" ");
        for(int i=0; i<q; i++)
        {
            int ele=Integer.parseInt(qu[i]);
            int[] ans=search(arr, ele);
            bw.write(ans[0]+" "+ans[1]);
            bw.newLine();
        }
        bw.flush();
    }
}
