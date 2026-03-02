import java.io.*;
public class occurrence
{
    public static int firstOcc(int[] arr, int ele)
    {
        int l=-1, r=arr.length;
        while(r-l>1) {
            int mid = l + ((r - l) / 2);
            if (arr[mid] < ele) //0
                l = mid;
            else //arr[mid]>=ele //1
                r = mid;
        }
        //first occurrence=first occurrence of 1 ie r
        return r;
    }
    public static int lastOcc(int[] arr, int ele)
    {
        int l=-1, r=arr.length;
        while(r-l>1) {
            int mid = l + ((r - l) / 2);
            if (arr[mid] <=ele) //0
                l = mid;
            else //arr[mid]>ele //1
                r = mid;
        }
        //last occurrence=last occurrence of 0 ie l
        return l;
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

        //search space is arr
        for(int i=0; i<q; i++)
        {
            int ele=Integer.parseInt(br.readLine());
            int first=firstOcc(arr, ele);
            int last=lastOcc(arr, ele);
            //3 cases
            //when ele is actually present in the array
            if((first>=0 && first<n && arr[first]==ele) && (last>=0 && last<n && arr[last]==ele))
                bw.write(first+" "+last);
            //2.all the smaller elements are present in array, ie all zeros
            //last=left=n-1 and first=right=n
            //3. all the larger elements are present in the array, ie all ones
            //left=last=-1, first=right=0
            else
                bw.write(-1+" "+-1);
            bw.newLine();
            bw.flush();
        }
        bw.close();
    }
}

