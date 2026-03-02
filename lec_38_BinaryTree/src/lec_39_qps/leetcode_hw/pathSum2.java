package lec_39_qps.leetcode_hw;
import java.util.*;
public class pathSum2
{
    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    class Solution {
        public List<List<Integer>> pathSum(TreeNode root, int targetSum)
        {
            List<List<Integer>> ans=new ArrayList<>();
            List<Integer> ll= new ArrayList<>();
            AddAllPathSum(root, targetSum, ll, ans);
            return ans;
        }

        public void AddAllPathSum(TreeNode root, int target, List<Integer> ll,  List<List<Integer>> ans)
        {
            if(root==null) return;
            //answer will be formed when target==0 and we are at the leaf node
            if(root.left==null && root.right==null && (target-root.val)==0){
                ll.add(root.val);
                ans.add(new ArrayList<>(ll));
                ll.removeLast();
                return;
            }
            //pehle maano ki mujhse answer aayega
            //and add yourself in ll
            ll.add(root.val);
            //now apne left child se answer mngao and then right se
            AddAllPathSum(root.left, target-root.val, ll, ans);
            AddAllPathSum(root.right, target-root.val, ll, ans);
            ll.removeLast();
        }
    }


    //pathSum3
    class Solution1 {
        public int pathSum(TreeNode root, int targetSum)
        {
            if(root==null) return 0;
            if(root.val==targetSum) count++;
            Countpaths(root.left, targetSum, root.val, true );
            Countpaths(root.right, targetSum, root.val, true );

            Countpaths(root.left, targetSum, 0, false);
            Countpaths(root.right, targetSum, 0, false);


            int ans=count;
            return ans;
        }
        int count=0;
        public void Countpaths(TreeNode root, int target, long currSum, boolean p){

            if(root==null)
                return;
            if((currSum+root.val)==target) {
                count++;
            }

            if(!p){
                //parent has not been included, i may not be included in path
                Countpaths(root.left, target, currSum, false );
                Countpaths(root.right, target, currSum, false );
            }
            //but if parent has been included, i have to be included in the path
            Countpaths(root.left, target, currSum+root.val, true );
            Countpaths(root.right, target, currSum+root.val, true );


        }

    }
}
