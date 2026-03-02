public class fixedSizewindowbasic
{
    public static void main(String[] args) {
        int[] arr={2, 3, 1, 4, 5, 4,6, 7, 2, 3};
        int k=3;
        //subarray of size 3 having sum maximum
        //1. pehle subarray ke liye kaam karo
        int sum=0, ans=0;
        for(int i=0; i<k; i++)
        {
            sum+=arr[i];
            ans+=arr[i];
        }
        //O(k)
        //2. grow, shrink, calculate or update ans
        for(int i=k; i<arr.length; i++)
        {
            //grow
            sum+=arr[i];
            //shrink
            sum-=arr[i-k];
            //update answer
            ans=Math.max(ans, sum);
        }

        System.out.println(ans);
    }
}

