package leetCodeHomeWork;
import java.util.*;

public class subsets2
{
    public static List<List<Integer>> ans= new ArrayList<>();

    public static void subsetUnique(int[] nums, int i, List<Integer> ll)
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
        subsetUnique(nums, i+1, ll);
        //backtrack
        ll.removeLast();

        //in this call do not include nums[i]
        //while excluding nums[i], also exclude all the other occurrences of nums[i]
        int idx= i+1;

        while(idx<nums.length && nums[idx]==nums[i])
            idx++;

        subsetUnique(nums, idx, ll);
    }

    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);

        int n=ss.nextInt();
        int[] nums=new int[n];
        //nums may contain duplicate elements now


        List<Integer> ll=new ArrayList<>();

        for(int i=0; i<n; i++)
            nums[i]=ss.nextInt();

        Arrays.sort(nums);

        subsetUnique(nums, 0, ll);
        System.out.println(ans);
    }
}
