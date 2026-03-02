package lec_34_monotonic_stack;
//import java.util.Scanner;
import java.util.Stack;
public class maximalRectangle
{
    public static void main(String[] args)
    {
        char[][] matrix = {
                {'1','0','1','0','0'},
                {'1','0','1','1','1'},
                {'1','1','1','1','1'},
                {'1','0','0','1','0'}
        };

        int[] arr=new int[matrix[0].length];
        int ans=0;
        //we will use the largest_Rectangle logic
        //first we will build the histogram from bottom to top
        //we can also build it top to bottom
        for(int i= matrix.length-1;i>=0; i--)
        {
            for(int j=0; j<arr.length; j++) {
                if (matrix[i][j] == '1') {
                    arr[j]++;
                }
                else{
                    arr[j]=0;
                }
            }

            ans=Math.max(ans, histogram.calculateArea(arr));
        }
        System.out.println(ans);
    }
}
