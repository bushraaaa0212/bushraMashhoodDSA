import java.util.*;
public class string_demo
{
    public static boolean equals(String s1, String s2)
    {
        if(s1==s2)
            return true;
        if(s1.length()!=s2.length())
            return false;
        for(int i=0; i<s1.length(); i++)
        {
            if(s1.charAt(i)!=s2.charAt(i))
                return false;
        }
        return true;
    }
    public static int compareTo(String s1, String s2)
    {
        int n=Math.min(s1.length(), s2.length());
        for(int i=0; i<n; i++)
        {
            if(s1.charAt(i)!=s2.charAt(i))
                return s1.charAt(i)-s2.charAt(i);
        }
        return s1.length()-s2.length();
    }
    public static void main(String[] args) {
        String s1="hello"; //pool
        String s2="hello"; //pool
        String s3=new String("hello"); //heap
        String s4=new String("hello"); //heapo
        System.out.println(s1==s2);
        System.out.println(s1==s3);
        System.out.println(s3==s4);
        //s1=s1+""; //s1 ki nayi copy bani in heap aur usme changes hue and ab uska address is stored in s1
        s1=s1.concat("bye");
        System.out.println(s1==s2);

        System.out.println(equals(s2, s3));
        String x="komal", y="kunal", z="raj", p="rajesh";
        System.out.println(compareTo(x, y));
        System.out.println(compareTo(z, p));

    }

}
