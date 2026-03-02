import java.io.*;
public class banban
{
    public static void main(String[] args) throws IOException
    {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in)) ;
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        int t=Integer.parseInt(br.readLine());
        while(t!=0)
        {
            int n=Integer.parseInt(br.readLine());
            int m=0;
            if(n%2==0)
                m=n/2;
            else
                m=(n/2)+1;
            bw.write(m+"");
            bw.newLine();
            int j=1, k=(3*n)-1;
            for(int i=1; i<=m; i++)
            {
                bw.write(j+" "+k);
                bw.newLine();
                j+=3;
                k-=3;
            }
            bw.flush();
            t--;
        }
        bw.close();
    }
}

