import java.util.*;
public class searchIn2Dmatrix
{
    public static boolean search(int[][] arr, int item)
    {
        int col=arr[0].length-1;
        int row=0;
        while(col>=0 && row<arr.length)
        {
          if(arr[row][col]==item)
          {
              return true;
          }
          else if(arr[row][col]>item)
          {
              col-=1;
          }
          else{
              row+=1;
          }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int[][] arr={{1,4,7,11,15},{2,5,8,12,19}, {3,6,9,16,22}, {10,13,14,17,24}, {18,21,23,26,30}};
        int ele=ss.nextInt();
        System.out.println(search(arr, ele));
    }
}
