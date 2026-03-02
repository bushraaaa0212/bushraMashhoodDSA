package lec_34_monotonic_stack;
import java.util.*;
public class GenerateNextGreatest
{
    public static int[] method1_onAnswer(int[] arr)
    {
        Stack<Integer> st=new Stack<>();
        int[] nge=new int[arr.length];
        nge[arr.length-1]=-1;

        for(int i=arr.length-2; i>=0; i--)
        {
            //if smaller, then element itself
            if(arr[i]<arr[i+1]) {
                nge[i]=arr[i+1];
                st.push(arr[i+1]); //pushing the current greater value onto stack
            }
            else{
                //arr[i] is greater than the element on its right
                //start comparing with elements in the stack
                while(!st.isEmpty() && arr[i]>st.peek()) st.pop();
                if(st.isEmpty()) nge[i]=-1;
                else{
                    nge[i]=st.peek();
                }
            }
        }
        return nge;
    }

    //this method is better because it is more structured
    //TC=O(n)

    public static int[] method2_storing_index(int[] arr)
    {
        Stack<Integer> st=new Stack<>();
        int[] nge=new int[arr.length];
        //traversing the array from left to right
        //pushing onto stack, those indices, jink abhi answer nahi mila hai
        st.push(0);

        for(int i=1; i<arr.length; i++)
        {
            while(!st.isEmpty() && arr[i]>arr[st.peek()])
            {
                int idx=st.pop();
                nge[idx]=arr[i];
            }
            st.push(i);
        }
        while(!st.isEmpty()) nge[st.pop()]=-1;
        return nge;
    }

    public static void display(int[] arr)
    {
        System.out.println();
        for(int i:arr) System.out.print(i+" ");
    }

    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++) arr[i]=ss.nextInt();
       // int[] nge=method1_onAnswer(arr);

        int[] nge2=method2_storing_index(arr);

        //display(nge);
        display(nge2);
    }
}
