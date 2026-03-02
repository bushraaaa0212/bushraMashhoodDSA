package lec_34_monotonic_stack;

import java.util.Scanner;
import java.util.Stack;

public class StockSpan {

    public static int[] calculateSpan(int[] arr)
    {
        Stack<Integer> st=new Stack<>();
        int[] ans=new int[arr.length];
        //traversing the array from left to right
        //pushing onto stack, those indices, jo kisi ka span ban sakte hain

        for(int i=0; i<arr.length; i++)
        {
            //jab tab stack khaali nahi ho jaata aur jab tak current element is greater than
            //what is in the stack
            //pop the stack
            while(!st.isEmpty() && arr[i]>arr[st.peek()])
            {
                st.pop(); // jo jo kisi ke span mein aat jaa rha hai, pop them

            }
            //calculate span
            if(!st.isEmpty()){
                //if stack is not empty
                //loop us index par aakr ruka hai
                //where the element is greater than the current element.
                //current element ka span hoga: uska index-that index
                ans[i]=i-st.peek();
            }
            else{
                //i tak ke saare elements uske span mein aagye
                //its span is i+1
                ans[i]=i+1;
            }
            st.push(i);
        }
        return ans;
    }
    public static void main(String[] args)
    {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++) arr[i]=ss.nextInt();

        int[] ans=calculateSpan(arr);

        //GenerateNextGreatest ob=new GenerateNextGreatest();
        GenerateNextGreatest.display(ans);
    }
}
