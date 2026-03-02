import java.io.*;
public class sortedBinaryArray
{
    public static int[] binarySearch(int[] arr)
    {
        int l=-1, r=arr.length;
        while(r-l>1)
        {
            int mid=l+((r-l)/2);
            if(arr[mid]==0)
                l=mid;
            else
                r=mid;
        }
        int[] a={l, r};
        return a;
    }
    public static void main(String[] args) throws IOException{
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        String[] str=br.readLine().split(" ");
        int[] arr=new int[n];
        for(int i=0; i<n; i++)
        {
            arr[i]=Integer.parseInt(str[i]);
        }
        int[] a=binarySearch(arr);
        bw.write(a[1]+" "+a[0]);
        bw.flush();
    }
}
