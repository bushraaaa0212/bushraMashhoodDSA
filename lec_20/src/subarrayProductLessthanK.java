public class subarrayProductLessthanK
{
    public static void main(String[] args) {
        int[] arr={1, 2, 3, 4, 2, 1};
        int k=10;
        //total number of contiguous subarrays whose product is less than k
        int p=1, ans=0;
        int si=0, ei=0;
        while(ei<arr.length)
        {
            //grow
            p*=arr[ei];
            //shrink
            while(p>=k && si<=ei)
            {
             p/=arr[si];
             si++;
            }
            //update answer
            ans+=(ei-si+1);
            ei++;
        }
        System.out.println(ans);

    }
}
