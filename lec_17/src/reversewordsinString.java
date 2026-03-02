import java.util.*;
public class reversewordsinString
{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        String s=ss.nextLine();
        s=s.trim();
        String arr[] = s.split(" +");
        String ans="";
        for(int i=arr.length-1; i>=0; i--)
            ans+=arr[i]+" ";
        ans=ans.trim();
        System.out.println(ans);

    }
}
