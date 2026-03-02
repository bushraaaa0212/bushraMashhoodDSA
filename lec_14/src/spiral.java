import java.util.*;
public class spiral
{
    public static List<Integer> spiralOrder(int[][] matrix)
    {
        int arr[][]=matrix;
        int te=arr.length*arr[0].length;
        ArrayList<Integer> ll = new ArrayList<>();
        int minr=0, minc=0, maxr=arr.length-1, maxc=arr[0].length-1;
        int c=0;
        while(c<te)
        {
            for(int i=minc; i<=maxc && c<te; i++)
            {
                ll.add(arr[minr][i]);
                c++;
            }
            minr++;
            for(int i=minr; i<=maxr && c<te; i++)
            {
                ll.add(arr[i][maxc]);
                c++;
            }
            maxc--;
            for(int i=maxc; i>=minc && c<te; i--)
            {
                ll.add(arr[maxr][i]);
                c++;
            }
            maxr--;
            for(int i=maxr; i>=minr && c<te; i--)
            {
                ll.add(arr[i][minc]);
                c++;
            }
            minc++;
        }

        return ll;

    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int[][] arr={{1,4,7,11,15},{2,5,8,12,19}, {3,6,9,16,22}, {10,13,14,17,24}, {18,21,23,26,30}};
        System.out.println(spiralOrder(arr));
    }
}
