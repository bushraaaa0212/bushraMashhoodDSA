import java.util.*;
public class allSubstringsLengthwise
{
    public static void main(String[] args) {
        String s="hello";
        for(int i =1; i<=s.length(); i++)
        {
            for(int j=0; j<=s.length()-i; j++)
                System.out.println(s.substring(j, j+i));
        }
    }
}
