import java.util.*;
public class palindromePartitioning
{
    public static List<List<String>> ans=new ArrayList<>();
    public static boolean isPalindrome(String s, int i, int j){
//        int i=0, j=s.length()-1;
        while(i<=j)
        {
            if(s.charAt(i)!=s.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }

//    public static void partition(String s, List<String> ll)
//    {
//        //first we will use substring to generate substrings for answer and;
//        //substring to modify the question string for each frame
//        if(s.isEmpty()) {
////            System.out.println(ans);
//            ans.add(new ArrayList<>(ll));
//            return;
//        }
//        for(int i=1; i<=s.length(); i++) {
//             String p=s.substring(0, i);
//             if(isPalindrome(p)) {
//                 ll.add(p); //this cannot be directly written in the function call because its return type is boolean
//                 partition(s.substring(i), ll);
//                 ll.removeLast();
//             }
//        }
//    }

    public static void partitionIterative(String s, List<String> ll, int start)
    {
        if(start>=s.length()) {
            ans.add(new ArrayList<>(ll));
            return;
        }
        for(int i=start+1; i<=s.length(); i++) {
            if(isPalindrome(s, start, i-1)) {
                ll.add(s.substring(start, i)); //this cannot be directly written in the function call because its return type is boolean
                partitionIterative(s, ll, i);
                ll.removeLast();
            }
        }
    }

    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        String s=ss.nextLine();
        List<String> ll=new ArrayList<>();
        partitionIterative(s, ll, 0);
        System.out.println(ans);

    }

}
