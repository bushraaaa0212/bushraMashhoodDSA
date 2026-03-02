import java.io.*;
public class helpRamu
{
    public static int calculateMincost(int[] arr, int c1, int c2)
    {
        int sum=0;
        for(int i=0; i<arr.length; i++)
        {
            sum+=Math.min((arr[i]*c1), c2);
        }
        return sum;
    }
public static void main(String[] args) throws IOException {
    BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int t=Integer.parseInt(br.readLine());
    while(t!=0) {
        String[] c = br.readLine().split(" ");
        int c1 = Integer.parseInt(c[0]);
        int c2 = Integer.parseInt(c[1]);
        int c3 = Integer.parseInt(c[2]);
        int c4 = Integer.parseInt(c[3]);
        String[] nANDm = br.readLine().split(" ");

        int n = Integer.parseInt(nANDm[0]);
        int m = Integer.parseInt(nANDm[1]);

        String[] str = br.readLine().split(" ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(str[i]);
        }
        str = br.readLine().split(" ");
        int[] arr2 = new int[m];
        for (int i = 0; i < m; i++) {
            arr2[i] = Integer.parseInt(str[i]);
        }
        int sum1 = Math.min(calculateMincost(arr, c1, c2), c3);
        int sum2 = Math.min(calculateMincost(arr2, c1, c2), c3);
        int ans = Math.min((sum1 + sum2), c4);
        bw.write(ans + "");
        bw.newLine();
        bw.flush();
        t--;
    }
    bw.close();
    }
}


