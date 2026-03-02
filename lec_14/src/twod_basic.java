import java.util.*;
public class twod_basic
{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int[][] arr=new int[4][5];
        System.out.println(arr); //[[I@37a71e93
        System.out.println(arr[0]); //[I@7e6cbb7a
        int[][] other=arr;
        System.out.println(other);//[[I@37a71e93
        //number of rows=arr.length;
        //number of columns=arr[0].length;
        System.out.println(arr.length+" "+arr[0].length);
        //traversing through the 2d matrix
        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[0].length; j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
