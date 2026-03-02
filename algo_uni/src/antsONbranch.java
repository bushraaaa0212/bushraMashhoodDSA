import java.util.*;
import java.io.*;
public class antsONbranch
{
    public static void main(String[] args) throws IOException
    {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder output = new StringBuilder();

        StringTokenizer st = new StringTokenizer(br.readLine());
        int nAnts = Integer.parseInt(st.nextToken());
        int length = Integer.parseInt(st.nextToken());

        int[] positionOfants=new int[nAnts];
        for(int i=0; i<positionOfants.length; i++)
        {
            positionOfants[i]=Integer.parseInt(st.nextToken());
        }
        int[] branch=new int[length];
        for(int i=0; i<nAnts; i++)
        {
            branch[positionOfants[i]]=Integer.parseInt(st.nextToken());
        }


    }
}
