package stackQP;

import java.util.Stack;

public class accessingOtherIndicesThroughRecursion
{

    public static void Insert(Stack<Integer> st, int item)
    {
        if(st.isEmpty())
            st.push(item);
        else{
            int x=st.pop();
            Insert(st, item);
            st.push(x);
        }
    }

    public static void reverse(Stack<Integer> st)
    {
        if(st.isEmpty())
            return;
        int x=st.pop();
        reverse(st);
        Insert(st, x);
    }

    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.push(60);
        st.push(70);
        for(int i: st)
            System.out.print(i+" ");
        Insert(st, 5);
        System.out.println();
        for(int i: st)
            System.out.print(i+" ");
        reverse(st);
        System.out.println();
        for(int i: st)
            System.out.print(i+" ");
    }
}
