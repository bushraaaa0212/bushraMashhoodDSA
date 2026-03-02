package stackQP;
import java.util.*;
public class constructSmallestDIString
{
    public static String createAnswer(String s)
    {
        Stack<Integer> st=new Stack<>();
        int[] arr=new int[s.length()+1];
        int c=1, d=0;
        for(int i=0; i<=s.length(); i++)
        {
            if(i==s.length() || s.charAt(i)=='I')
            {
                arr[i]=c++;
//                int j=i-1;
//                while(d!=0)
//                {
//                    arr[j]=c++;
//                    d--;
//                    j--;
//                }

                while(!st.isEmpty())
                {
                    int idx=st.pop();
                    arr[idx]=c++;
                }
            }
            else{
                //d++;
                st.push(i);
            }
        }

        StringBuilder sb=new StringBuilder();
        for(int i=0; i<arr.length; i++) sb.append(arr[i]);
        return sb.toString();
    }
    public static void main(String[] args)
    {
        Scanner ss=new Scanner(System.in);
        String pattern=ss.nextLine();
        String num=createAnswer(pattern);
        System.out.println(num);

    }
}
