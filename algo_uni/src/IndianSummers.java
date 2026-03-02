
import java.util.*;
import java.io.*;

public class IndianSummers
{
    public static void main(String[] args) throws IOException
    {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        String[] arr=new String[n];
        for(int i=0; i<n; i++)
            arr[i]=br.readLine();

        // Convert array to list, then to a Set to remove duplicates
        Set<String> leaves = new HashSet<>(Arrays.asList(arr));



        System.out.println(leaves.size());
    }
}
