import java.util.*;
public class chocolateproblem
{
    public static boolean isPalindrome(String s)
    {
        int n=s.length();
        if(n==0 || n==1)
        {
            return true;
        }
        int[] arr=new int[26];
        //filling the frequency array
        for (int i=0; i<n; i++)
        {
            char ch=s.charAt(i);
            arr[ch-97]+=1;
        }
        //calculating the number of terms that occurred odd number of times in the String
        int odds=0;
        for(int i=0; i<26; i++)
        {
            if(arr[i]%2!=0)
            {
                odds+=1;
            }
        }
        if(n%2==0)
        {
            //then odds should be 0
            return odds==0;
        }
        else{
            return odds==1;
        }
    }
    public static void main(String[] args)
    {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt(); //length of the string
        int k=ss.nextInt(); //no. of tries
        ss.nextLine();
        String s=ss.nextLine();
        while(k!=0)
        {
            int l=ss.nextInt();
            int r=ss.nextInt();
            //1 based indexing
            //substring(i, j) i is inclusive while j is not
            //extract the substring
            String sub=s.substring(l-1, r);
            if(isPalindrome(sub))
            {
                System.out.println("Yes");
            }
            else{
                System.out.println("No");
            }
            k--;
        }
    }
}
