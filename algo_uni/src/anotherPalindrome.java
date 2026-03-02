import java.util.*;
public class anotherPalindrome{
    public static boolean canbe(String s)
    {
        int n=s.length();
        if(n==1 || n==3)
            return false;
        //all the letters should not be same, whatever is the value of n
        //agar even hain toh saare same nahi hone chahiye
        //aur agar odd hai, toh sirf 2 characters tabhi ho sakte hain when the
        //letter that is occurring odd no. of times has frequency >=3
        //make a frequency array
        int[] f=new int[26];
        for(int i=0; i<n; i++)
        {
            char ch=s.charAt(i);
            int idx=(int)ch-97;
            f[idx]+=1;
        }
        //counting the number of different letters
        int c=0, odds=0, indx_of_odd=0;
        for(int i= 0; i<26; i++)
        {
            if(f[i]!=0)
            {
                c+=1;
                if(f[i]%2!=0) //only one such element will exist and that too when n is odd
                {
                    indx_of_odd = i;
                    odds += 1;
                }
            }
        }
        if(c==1)
            return false;
        //yaha tak aana means c is not ==1
        //so if n is even toh wo hamesha doosra palindrome de dega
        //but if n is odd
        if(f[indx_of_odd]==1)
        {
            //then c should not be equal to 2
            return c!=2;
        }
        //means jo odd baar aarha hai uski frequency 3 ya usse zyada hai
        //always can be
        return true;
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int t=ss.nextInt();
        ss.nextLine();
        while (t!=0)
        {
            String s=ss.nextLine();
            if(canbe(s))
            {
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
            t--;
        }
    }
}
