import java.io.*;
import java.util.Arrays;

public class rangeSearchQuery
{
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    //for 1st occurrence of a number greater than or equal to l
    public static int first(int[] arr, int ele)
    {
        //if arr[i]<4 //0
        //else //1
        //we will return the first occurrence of 1
        int l=-1, r=arr.length;
        while(r-l>1)
        {
            int mid= l+ ((r-l)/2);
            if(arr[mid]<ele)//0
                l=mid;
            else
                r=mid;
        }
        return r;
    }

    //for last occurrence of a number less than or equal to r
    public static int last(int[] arr, int ele)
    {
        //if arr[i]<=7 //0
        //else //1
        //we will return the last occurrence of 0
        int l=-1, r=arr.length;
        while(r-l>1)
        {
            int mid= l+ ((r-l)/2);
            if(arr[mid]<=ele)//0
                l=mid;
            else
                r=mid;
        }
        return l;
    }

    //to calculate the total number of elements in the range l and r
    public static int total(int[] arr, int l, int r) throws IOException
    {
        int firstofL=first(arr, l);
        int LastOfR=last(arr, r);
//        bw.write(firstofL+"  "+LastOfR);
        if(firstofL>LastOfR)
            return 0;
//        bw.flush();
        int total= (LastOfR-firstofL)+1;
        return total;
    }


    public static void main(String[] args) throws IOException{
        String[] nq=br.readLine().split(" ");
        int n=Integer.parseInt(nq[0]);
        int q=Integer.parseInt(nq[1]);
        String[] Nntegrs=br.readLine().split(" ");
        int[] arr=new int[n];
        for(int i=0; i<n ;i++)
            arr[i]=Integer.parseInt(Nntegrs[i]);
        Arrays.sort(arr);
        for(int i=0; i<q; i++)
        {
            String[] lr=br.readLine().split(" ");
            int l=Integer.parseInt(lr[0]);
            int r=Integer.parseInt(lr[1]);
            int ans=total(arr, l, r);
            bw.write(ans+" ");
        }
        bw.flush();
    }
}
