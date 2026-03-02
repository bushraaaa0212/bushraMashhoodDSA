package lec_39_qps;
import java.util.*;
public class SymmetricTree
{
    //structurally same
    //mirror : 2 trees
    //symmetric : same  tree
    //exactly equal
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
        public boolean isSymmetric(TreeNode root)
        {
            return isMirror(root.left, root.right);
        }

        public boolean isMirror(TreeNode r1, TreeNode r2)
        {
            if(r1==null && r2==null) return true;
            if(r1==null || r2==null) return false;
            if(r1.val!=r2.val) return false;
            boolean l=isMirror(r1.left, r2.right);
            boolean r=isMirror(r1.right, r2.left);

            return (l&&r);
        }

        public boolean isSame(TreeNode r1, TreeNode r2)
        {
            if(r1==null && r2==null) return true;
            if(r1==null || r2==null) return false;
            if(r1.val!=r2.val) return false;
            boolean l=isSame(r1.left, r2.left);
            boolean r=isSame(r1.right, r2.right);

            return (l&&r);
        }

        //flip equivalent Binary Tree
        public boolean isFlipSame(TreeNode r1, TreeNode r2)
        {
            //ya toh flip karke ie mirror se answer banega
            //ye bina flip kare equal se
            //pehle har level pe mirror check ho kar aayega

            if(r1==null && r2==null) return true;
            if(r1==null || r2==null) return false;
            if(r1.val!=r2.val) return false;

            //this is the call for mirror
            boolean flip=isFlipSame(r1.left, r2.right) && isFlipSame(r1.right, r2.left);
            //this is the call for equal
            boolean noFlip=isFlipSame(r1.left, r2.left) && isFlipSame(r1.right, r2.right);

            return flip || noFlip;
        }

        //path Sum
        public boolean hasPathSum(TreeNode r, int t)
        {
            if(r==null) return false;
            if(r.left==null && r.right==null) return (r.val-t ==0);

            boolean l=hasPathSum(r.left, t-r.val);
            boolean hr=hasPathSum(r.right, t-r.val);

            return l || hr;
        }

        //Sum root to Leaf Numbers
        public int sum(TreeNode root, int s)
        {
            if(root==null) return 0;
            if(root.left==null && root.right==null) return s*10 + root.val;

            int l= sum(root.left, s*10 +root.val );
            int r= sum(root.right, s*10+ root.val);

            return l+r;
        }

        //v. imp. question
        //view of a tree
        //top, bottom: done using map
        //left, right
        //left view: har level ke left most nodes
        //1. level order traversal: 1st node in every level
        //right view: har level ka right-most node
        //1. level order traversal: last node in every level
        //but we will do this using recursion


        int max_Depth=0;

        public List<Integer> rightSideView(TreeNode root)
        {
            List<Integer> ll=new ArrayList<>();
            rightView(root, 1, ll);
            return ll;
        }

        public void rightView(TreeNode root, int curr_level, List<Integer> ll){
            if(root==null) return;
            if(curr_level>max_Depth){
                //add answer in list
                max_Depth=curr_level;
                ll.add(root.val);
            }

            //left view mein bas call ka order exchange ho jaayega
            rightView(root.right, curr_level+1, ll);
            rightView(root.left, curr_level+1, ll);
        }

        //LCA of binary Tree
        //also an important
        //this is the simplest solution
        public TreeNode LCA(TreeNode root, TreeNode p, TreeNode q)
        {
            if(root==null) return null;

            //agar ek tree (or subtree) ke root se hi match hogaya, then definitrly
            //that will be the Lowest common ancestor
            if(root==p || root==q) return root;

            //find in left Subtree
            TreeNode l=LCA(root.left, p, q);

            //find in right Subtree
            //these will have the address of the node which has p or q
            TreeNode r=LCA(root.right, p, q);

            if(l!=null && r!=null) return root;

            if(l==null) return r;

            return l;
        }



    }
}
