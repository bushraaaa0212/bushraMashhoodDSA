package lec_34_monotonic_stack.leetcodeHomework;
import lec_34_monotonic_stack.GenerateNextGreatest;

import java.util.Scanner;
import java.util.Stack;

public class dailyTemperatures
{
    public static int[] calculateDays(int[] arr)
    {
        Stack<Integer> st=new Stack<>();
        //the element for which answer has to be calculated goes into stack
        //when the answer has been calculated for it, we pop the element
        int[] ans=new int[arr.length];
        for(int i=0; i<arr.length; i++)
        {
            while(!st.isEmpty() && arr[i]>arr[st.peek()])
            {
                int idx=st.pop();
                ans[idx]=(i-idx);
            }
            st.push(i);
        }

        //for the remaining elements, fill 0
//        while(!st.isEmpty()){
//            ans[st.pop()]=0;
//        }
        //array is already initialized with 0

        return ans;
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] temperature =new int[n];
        for(int i=0; i<n; i++) temperature[i]=ss.nextInt();

        int[] ans=calculateDays(temperature);
        GenerateNextGreatest.display(ans);
    }

}
