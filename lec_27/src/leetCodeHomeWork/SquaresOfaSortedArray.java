package leetCodeHomeWork;
//https://leetcode.com/problems/squares-of-a-sorted-array/
public class SquaresOfaSortedArray
{
    public static int[] sortedSquares(int[] nums)
    {
        int[] ans=new int[nums.length];
        int k=nums.length-1;
        //2 pointer approach
        int i=0, j=nums.length -1;
        while(i<=j)
        {
            int a=nums[i];
            int b=nums[j];
            if(a*a > b*b)
            {
                ans[k]=a*a;
                i++;
            }
            else{
                ans[k]=b*b;
                j--;
            }
            k--;
        }

        return ans;
    }

}
