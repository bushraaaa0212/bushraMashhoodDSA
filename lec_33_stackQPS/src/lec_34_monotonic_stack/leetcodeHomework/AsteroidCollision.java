package lec_34_monotonic_stack.leetcodeHomework;

import lec_34_monotonic_stack.GenerateNextGreatest;

import java.util.Scanner;
import java.util.Stack;

public class AsteroidCollision
{
    public static int[] afterCollision(int[] arr)
    {
        Stack<Integer> st=new Stack<>();
        //for storing asteroids that are still alive

        for(int i=0; i<arr.length; i++)
        {
            if(!st.isEmpty()) {
                //means stack is not empty
                //compare the signs of the current element
                //and the element at the top of the stack
                //if ++ || -- || -+ then push onto stack
                int top = arr[st.peek()];
                if (!((top * arr[i]) >= 0 || (top <= 0 && arr[i] >= 0))) {
                    //handling all three conditions of collisions
                    while (!st.isEmpty() && arr[st.peek()] >= 0 && Math.abs(arr[i]) > arr[st.peek()]) st.pop();
                    if (!st.isEmpty() && arr[st.peek()] > Math.abs(arr[i])) continue;
                    if (!st.isEmpty() && arr[st.peek()] == Math.abs(arr[i])) {
                        st.pop();
                        continue;
                    }
                }
                st.push(i);
            }
            else{
                st.push(i);
            }
        }

        int[] ans=new int[st.size()];
        int i=ans.length-1;
        while(!st.isEmpty()){
            int idx=st.pop();
            ans[i]=arr[idx];
            i--;
        }
        return ans;
    }


    public static void main(String[] args) {

        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++) arr[i]=ss.nextInt();

        int[] ans=afterCollision(arr);
        GenerateNextGreatest.display(ans);

    }
}
