package stackQP;
import java.util.*;
public class validparanthesis
{
    public static boolean checkValid(String s)
    {
        if(s.length()==1) return false;
        Stack<Character> open=new Stack<>();
        for(int i=0; i<s.length(); i++)
        {
            char ch=s.charAt(i);
            //if open bracket then push onto stack
            if(ch=='[' || ch=='(' || ch=='{') open.push(ch);
            //else it is a closed bracket
            else {
                //check if stack is empty
                //if stack is empty then return false
                if (open.isEmpty()) return false;
                char oc = open.peek();
                if (ch == ')' && oc != '(') return false;
                if (ch == ']' && oc != '[') return false;
                if (ch == '}' && oc != '{') return false;
                oc=open.pop();
            }
        }
        if(!open.isEmpty()) return false;
        return true;
    }


    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        String s=ss.nextLine();
        boolean ans=checkValid(s);
        System.out.println(ans);
    }
}
