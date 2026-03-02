package stackQP;
import java.util.*;
public class BaseBallGame
{
    public static int CalculateSum(String[] arr)
    {
        Stack<Integer> st=new Stack<>();
        for(int i=0; i<arr.length; i++)
        {
            String ch=arr[i];
            if(ch.equals("C")) st.pop();
            else if(ch.equals("D"))
            {
                int f=st.peek();
                int n=f*2;
                st.push(n);
            }
            else if(ch.equals("+"))
            {
                int f=st.pop();
                int s=st.pop();
                int sum=f+s;
                st.push(s);
                st.push(f);
                st.push(sum);
            }
            else{
                //the string is a number
                int n=Integer.parseInt(ch);
                st.push(n);
            }
        }
        int sum=0;
        for(int i: st) sum+=i;
        return sum;
    }

    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        String[] operations=new String[n];
        for(String i: operations) i=ss.next();
        int ans=CalculateSum(operations);
        System.out.println(ans);
    }
}
