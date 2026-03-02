import java.util.*;
public class CBnumber
{
    public static boolean isVisited(boolean[] arr, int i , int j)
    {
        for(int k=i; k<=j; k++)
        {
            if(arr[k])
            {
                return true;
            }
        }
        return false;
    }
    public static boolean isCB(long n)
    {
        if(n==0 || n==1)
            return false;
        int[] arr={2, 3, 5, 7, 11, 13, 17, 19, 23, 29};
        for(int i=0; i<arr.length; i++)
        {
            if(n==arr[i])
                return true;
        }
        for(int i=0; i<arr.length; i++)
        {
            if(n%arr[i]==0)
                return false;
        }
        return true;
    }
    public static int Cbnumbers(String s)
    {
        boolean[] visited=new boolean[s.length()];
        int c=0;
        //generating the substrings of that number length wise for maximum cb numbers
        for(int i =1; i<=s.length(); i++)
        {
            for(int j=0; j<=s.length()-i; j++) {
                String k=s.substring(j, j + i);
                long n=Long.parseLong(k); //now k has that number
                if(isCB(n) && (!isVisited(visited, j, j+i-1)))
                {
                    //mark the avisited array
                    for(int l=j; l<(i+j); l++)
                        visited[l]=true;
                    c++;
                }
            }
        }
        return c;
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        String s=ss.nextLine();
        System.out.println(Cbnumbers(s));
    }
}

