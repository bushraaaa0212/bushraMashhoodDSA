package leetCodeHomeWork;
import java.util.*;
public class subsets
{

    public static List<List<Integer>> ans= new ArrayList<>();

    public static void subset(int[] nums, int i, List<Integer> ll)
    {
        if(i >= nums.length)
        {
            //answer has been formed
            ans.add(new ArrayList<>(ll));
            return;
        }

        //"i" is to iterate over nums
        //in one call include nums[i] in answer
        ll.add(nums[i]);
        subset(nums, i+1, ll);
        //backtrack
        ll.removeLast();

        //in this call do not include nums[i]
        subset(nums, i+1, ll);
    }

    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);

        int n=ss.nextInt();
        int[] nums=new int[n];


        List<Integer> ll=new ArrayList<>();

        for(int i=0; i<n; i++)
            nums[i]=ss.nextInt();

        subset(nums, 0, ll);
        System.out.println(ans);
    }
}
