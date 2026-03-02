import java.util.*;
public class wavePrint
{
    public static void printwave(int[][] arr)
    {
       for(int i=0; i< arr.length; i++)
       {
           if(i%2==0)
           {
               for(int j=0; j<arr[i].length; j++)
                   System.out.print(arr[i][j]+" ");
           }
           else {
               for(int j=arr[i].length-1; j>=0; j--)
                   System.out.print(arr[i][j]+" ");
           }
       }

    }

    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int m=ss.nextInt();
        int n=ss.nextInt();
        int[][] arr=new int[m][n];
        for(int i=0; i<m; i++)
            for(int j=0; j<n; j++)
                arr[i][j]=ss.nextInt();
        printwave(arr);


    }
}
