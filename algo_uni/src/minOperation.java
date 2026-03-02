import java.io.*;
public class minOperation
{
    public static int Count(int[] arr)
    {
        int one=0, zero=0;
        for(int i=0; i<arr.length; i++)
        {
            if(arr[i]==0)
                zero++;
            else
                one++;
        }
        return Math.min(zero, one);
    }
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        int n=Integer.parseInt(br.readLine());
        String[] a=br.readLine().split(" ");
        int[] arr=new int[n];
        for(int i=0; i<n; i++)
        {
            int ele=Integer.parseInt(a[i]);
            if(ele%2==0)
                arr[i]=0;
            else
                arr[i]=1;
        }

        bw.write(Count(arr)+"");
        bw.flush();

    }

}