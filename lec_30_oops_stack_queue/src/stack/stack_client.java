package stack;

public class stack_client
{
    public static void main(String[] args) throws Exception{

        stack st = new stack(10);
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        System.out.println(st.pop());
        st.Display();
        System.out.println(st.peek());
        st.push(60);
        st.Display();
    }

}
