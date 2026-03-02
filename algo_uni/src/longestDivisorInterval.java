import java.io.*;
public class longestDivisorInterval
{
    public static void main(String[] args) throws IOException
    {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in)) ;
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        int t=Integer.parseInt(br.readLine());
        while(t!=0)
        {
            long n=Long.parseLong(br.readLine());
            if(n%2!=0)
            {
                bw.write("1");
            }
            else if( n%3!=0)
            {
                bw.write("2");
            }
            else{
                int ans=3; //1, 2, 3
                int i=4;
                while(n%i==0)
                {
                    ans++;
                    i++;
                }
                bw.write(ans+"");
            }
            bw.newLine();
            bw.flush();
            t--;
        }
        bw.close();
    }
}

