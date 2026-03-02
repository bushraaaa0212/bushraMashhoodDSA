import java.io.*;
public class bsearch
{
    public static int binarySearch(int[] arr, int ele)
    {
        int l=-1, r=arr.length;
        while(r-l>1)
        {
            int mid=l+((r-l)/2);
            if(arr[mid]<ele) //0
                l=mid;
            else //arr[mid]>=ele //1
                r=mid;
        }
        return r;
    }
    public static void main(String[] args) throws IOException{
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String[] nANDq=br.readLine().split(" ");
        int n=Integer.parseInt(nANDq[0]);
        int q=Integer.parseInt(nANDq[1]);
        String[] str=br.readLine().split(" ");
        int[] arr=new int[n];
        for(int i=0; i<n; i++)
        {
            arr[i]=Integer.parseInt(str[i]);
        }
        String[] queries=br.readLine().split(" ");
        int[] qu=new int[q];
        for(int i=0; i<q; i++)
        {
            qu[i]=Integer.parseInt(queries[i]);
        }
        //taking input is now completed
        int[] ans=new int[q];
        //arr array is our search space
        for(int i=0; i<q; i++)
        {
            int ele=qu[i]; //element to be searched
            ans[i]=binarySearch(arr, ele);
        }
        //displaying the output
        for(int i=0; i<q; i++)
        {
            bw.write(ans[i]+" ");
            bw.newLine();
            bw.flush();
        }
    }
}

