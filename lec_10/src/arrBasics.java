import java.util.*;
public class arrBasics
{
    public static void fun(int[] arr)
    {
        System.out.println(arr);
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int[] arr={1,2,3,4};
        int[] arr1=new int[]{1,2,3,4,5,};
        int[] arr0=new int[0];
        int[] arr01=arr0;
        System.out.println(arr0);
        System.out.println(arr01);
        fun(arr0);

    }

}
