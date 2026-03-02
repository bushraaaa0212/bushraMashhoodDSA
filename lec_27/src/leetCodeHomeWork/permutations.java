package leetCodeHomeWork;
import java.util.*;

public class permutations
{
    public static List<List<Integer>> ans= new ArrayList<>();

    //we cannot use substring in arrays
    //and substring is never used for competetive purposes
    //because it creates a new string for each frame
    //that is why we keep the original array intact and;
    //use another array used[] to keep track of those indices of nums that have been added to the answer

    public static void generatePermutations(int[] nums, List<Integer> ll, boolean[] used)
    {
        if(ll.size()== nums.length)//all the elements have been used
        {
            ans.add(new ArrayList<>(ll));
            return;
        }

        for(int i=0; i<nums.length; i++)
        {
            if(used[i]) continue;
            //this index has not been used yet

            used[i]=true;
            ll.add(nums[i]);
            generatePermutations(nums, ll, used);

            //backtrack
            used[i]=false;
            ll.removeLast();
        }

    }

    public static void generatePermutationsUnique(int[] nums, List<Integer> ll, boolean[] used)
    {
        if(ll.size()== nums.length)//all the elements have been used
        {
            ans.add(new ArrayList<>(ll));
            return;
        }

        for(int i=0; i<nums.length; i++)
        {

            if(used[i]) continue;
            //this index has already been used in this permutation

            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1])
                continue;

            used[i]=true;
            ll.add(nums[i]);
            generatePermutationsUnique(nums, ll, used);

            //backtrack
            used[i]=false;
            ll.removeLast();
        }

    }

    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] nums=new int[n];

        for(int i=0; i<n; i++)
            nums[i]=ss.nextInt();

        List<Integer> ll=new ArrayList<>();

        boolean[] used=new boolean[n];

//        generatePermutations(nums, ll, used);
//        System.out.println(ans);

        //to generate unique permutations, sort the array and;
        //skip the element if for it, answer has been calculated once
        Arrays.sort(nums);

        generatePermutationsUnique(nums, ll, used);
        System.out.println(ans);


        //nums has unique elements
        //we have to generate all the permutations of the elements in nums


    }

}
