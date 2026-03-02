import java.io.*;

public class oddQueries
{
    public static void main(String[] args) throws IOException
    {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in)) ;
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        int t=Integer.parseInt(br.readLine());
        while(t!=0)
        {
            String nAndq=br.readLine();
            int n=Integer.parseInt(nAndq.split(" ")[0]); //size of array
            int q=Integer.parseInt(nAndq.split(" ")[1]); //number of queries
            String[] arrayElements=br.readLine().split(" ");
            int[] arr=new int[n];
            for(int i=0; i<n; i++)
                arr[i]=Integer.parseInt(arrayElements[i]);
            //calculating the prefix sum array
            int[] psum=new int[n];
            psum[0]=arr[0];
            //psum[i]=psum[i-1]+arr[i]
            //represents the sum of arr elements till that posn
            for(int i=1; i<n; i++)
                psum[i]=psum[i-1]+arr[i];
            for(int i=1; i<=q; i++)
            {
                String lAndrAndk=br.readLine();
                int l=Integer.parseInt(lAndrAndk.split(" ")[0]);
                int r=Integer.parseInt(lAndrAndk.split(" ")[1]);
                int k=Integer.parseInt(lAndrAndk.split(" ")[2]);
                l=l-1;
                r=r-1;
                int numberOfelements=(r-l+1);
                int difference=psum[r] - (l > 0 ? psum[l - 1] : 0); //sum of al, al+1...ar
                int sum=(k*numberOfelements);
                int finalSumOfarray=(psum[n-1]-difference)+sum;
                if(finalSumOfarray%2!=0)
                    bw.write("YES");
                else
                    bw.write("NO");
                bw.newLine();
                bw.flush();
            }
            t--;
        }
        bw.close();
    }
}
