package stack;

import java.util.Stack;

public class javaStack
{
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.push(60);
        // get
        System.out.println(st.peek());
        // delete
        System.out.println(st.pop());
        System.out.println(st.peek());
        System.out.println(st.size());
        for (int v : st) {
            System.out.print(v + " ");
        }
    }
}
