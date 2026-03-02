package stackQP;
import java.util.*;
public class findTheClelebrity
{
    static int[][] knows={{0, 1, 1, 1}, {1, 0, 1, 1}, {0, 0, 0, 0}, {1, 1, 1, 0}};
    public static int findCeleb(int n)
    {
        Stack<Integer> st=new Stack<>();
        for(int i=0; i<n; i++) st.push(i);

        while(st.size()>1)
        {
            int a=st.pop();
            int b=st.pop();
            if(knows[a][b]==1)
                //a knows b, a cannot be celeb
                st.push(b);
            else st.push(a);
        }

        int candidate=st.pop();
        for(int i=0; i<n; i++)
        {
            if(i==candidate) continue;
            if(knows[candidate][i]==1) return -1;
            if(knows[i][candidate]==0) return -1;
        }
        return candidate;
    }

    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=4;
        int celeb=findCeleb(n);
        System.out.println(celeb);
    }
}
