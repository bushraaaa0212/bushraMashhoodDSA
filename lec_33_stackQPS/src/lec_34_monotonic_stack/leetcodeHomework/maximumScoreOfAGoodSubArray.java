package lec_34_monotonic_stack.leetcodeHomework;
import lec_34_monotonic_stack.GenerateNextGreatest;

import java.util.*;
public class maximumScoreOfAGoodSubArray
{
    public static int minimum(int[] arr, int k)
    {
        int left=k, right=k;
        int currMin=arr[k];
        int ans=arr[k];

        while(left>0 && right<arr.length-1)
        {
            if(arr[left-1]>arr[right+1])
            {
                //expand the array towards left
                left--;
                currMin=Math.min(currMin, arr[left]);
                ans= Math.max(currMin* (right-left+1), ans);
            }
            else{
                //expand towards right
                right++;
                currMin=Math.min(currMin, arr[right]);
                ans= Math.max(currMin* (right-left+1), ans);
            }
        }
        //for the rest of the elemenmts
        while(left>0)
        {
            left--;
            currMin=Math.min(currMin, arr[left]);
            ans= Math.max(currMin* (right-left+1), ans);
        }
        while(right<arr.length-1)
        {
            right++;
            currMin=Math.min(currMin, arr[right]);
            ans= Math.max(currMin* (right-left+1), ans);
        }
        return ans;
    }

    //score can be calculated in the first loop
    //but for concept building, this is good
    public static int maxScoreUsingStack(int[] arr, int k)
    {
        int[] lsmallest=new int[arr.length];
        int[] rsmallest=new int[arr.length];
        Arrays.fill(lsmallest, -1);
        Arrays.fill(rsmallest, arr.length);
        int score=0;

        Stack<Integer> st=new Stack<>();

        for(int i=0; i<arr.length; i++)
        {
            while(!st.isEmpty() && arr[i]<arr[st.peek()])
            {
                int idx=st.pop();
                rsmallest[idx]=i;
                if(!st.isEmpty()) lsmallest[idx]=st.peek();
            }
            st.push(i);
        }
        //for the elements still in stack
        while(st.size()!=1)
        {
            int idx=st.pop();
            lsmallest[idx]=st.peek();
        }
        //for debugging
        //GenerateNextGreatest.display(lsmallest);
        //GenerateNextGreatest.display(rsmallest);
        //System.out.println();

        //calculation of score
        for(int i=0; i<arr.length; i++)
        {
            int left_boundary=lsmallest[i]+1;
            int right_boundary=rsmallest[i]-1;
            if(k>=left_boundary && k<=right_boundary)
            {
                //calculate area
                int ht=arr[i];
                score=Math.max(score, ht*(right_boundary-left_boundary+1));
                //System.out.println(score);
            }
        }

        return score;
    }

    //standard solution
    public static int maxScoreUsingStacks(int[] arr, int k)
    {
        int n = arr.length;
        int score = 0;

        ArrayDeque<Integer> st = new ArrayDeque<>();

        // traverse till n, treating n as a virtual boundary
        for(int i = 0; i <= n; i++)
        {
            int curr = (i == n) ? 0 : arr[i];

            while(!st.isEmpty() && curr < arr[st.peekLast()])
            {
                int idx = st.removeLast();
                int left = st.isEmpty() ? -1 : st.peekLast();
                int right = i;

                int leftBoundary = left + 1;
                int rightBoundary = right - 1;

                // check if k lies inside this window
                if(k >= leftBoundary && k <= rightBoundary)
                {
                    int width = rightBoundary - leftBoundary + 1;
                    score = Math.max(score, arr[idx] * width);
                }
            }
            st.addLast(i);
        }

        return score;
    }


    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);

        int n=ss.nextInt();
        int[] nums=new int[n];
        for(int i=0; i<nums.length; i++) nums[i]=ss.nextInt();
        int k=ss.nextInt();
        //The score of a sub-array (i, j) =
        //the min element from index i to j in the array
        //*(j-i+1)
        //given that i<=k<=j //good sub-array

        //return the maximum possible score
        //int ans=minimum(nums, k);
        int ans=maxScoreUsingStack(nums, k);
        System.out.println();
        System.out.println(ans);

    }

}
