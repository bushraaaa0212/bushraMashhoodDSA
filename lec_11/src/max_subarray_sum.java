import java.util.*;
public class max_subarray_sum {
    public static void display(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        Scanner ss = new Scanner(System.in);
        int n = ss.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = ss.nextInt();
        }
        //tc=o(n square)
        int ans= Integer.MIN_VALUE;
//        for(int i=0; i< arr.length; i++)//represents subarray kahan se start ho raha hai
//        {
//            int sum=0;
//            for(int j=i; j<arr.length; j++)//represents subarray kahan tak jaa raha hai
//            {
//                sum+=arr[j];
//                ans=Math.max(ans, sum);
//            }
//        }
        //kadanes algorithm
        int sum=0;
        //yahan start point fix hai.
        //bas jaise hi sum negative hoga, we will change the start point
        //because a negative sum will always, decrease the sum of the following subarray
        for(int i=0; i<arr.length; i++)
        {
         sum+=arr[i];
         ans=Math.max(ans, sum);
         if(sum<0)
             sum=0;
        }
        System.out.println(ans);
//        display(arr);
    }
}
