package lec_40_binarySearchTree.leetcode;

public class insertIntoABinarySearchTree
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
        //we will always at a node into at the leaf node
        public TreeNode insertIntoBST(TreeNode root, int val)
        {
            if(root==null){
                TreeNode nn=new TreeNode(val);
                return nn;
            }
            if(val<root.val)
            {
                //it has to be inserted into the left child of the current root
                root.left=insertIntoBST(root.left, val);
            }
            else{
                root.right=insertIntoBST(root.right, val);
            }
            return root;
        }

        //diameter of a binary tree or bst (doesn't matter here, only structure matters here)
        //very important question
        //time complexity is not O(n)

        //1. height of the tree
        public int height(TreeNode root)
        {
            if(root==null)  return -1;
            int l=height(root.left);
            int r=height(root.right);
            return Math.max(l, r)+1;
        }

        //2. finding out a diameter
        //max(diameterOfLeftSubTree, diameterOfRightSubTree, DiameterThatPassesThroughTheRoot)
        //TC=(n square)
        //for every node, height is also calculated
        //T(n)= 4T(n/2)+ Constant

        //to do it in lesser time,
        //jab left aur right diameter is being returned
        //tab saath mein height bhi return kardo
        //so that selfDiameter mein firse ht calculate
        // na karni pade left subtree and right subtree ki

        public int diameter(TreeNode root)
        {
            if(root==null) return 0;

            int ld=diameter(root.left);

            int rd=diameter(root.right);

            int sd=height(root.left)+height(root.right)+2;

            return Math.max(sd, Math.max(rd, ld));
        }

        //making TC O(n)
        class diaHeight{
            int dia=0;
            int ht=-1;
        }

        public diaHeight diameter1(TreeNode root)
        {
            if(root==null) return new diaHeight();

            diaHeight ld=diameter1(root.left);
            diaHeight rd=diameter1(root.right);

            diaHeight sd=new diaHeight();
            sd.ht= Math.max(ld.ht, rd.ht)+1;
            int selfDiameter= ld.ht +rd.ht +2;

            sd.dia=Math.max(selfDiameter, Math.max(ld.dia, rd.dia));
            return sd;
        }


        //deletion of a node in BST
        public TreeNode delete(TreeNode root, int key)
        {
            if(root== null) return null;
            if(key<root.val)
                root.left=delete(root.left, key);
            else if(key>root.val)
                root.right=delete(root.right, key);
            else{
                //data mil gaya
                //1. having single or no child
                if(root.right==null) return root.left;
                else if(root.left==null) return root.right;
                else{
                    //no child is null
                    //can be replaced with in order predecessor or successor
                    //predecessor: max from left subtree
                    //successor: min from right subtree
                    int max=maxFromLeftSubTree(root.left);
                    root.val=max;
                    root.left=delete(root.left, max);
                }
            }
            return root;
        }

        public int maxFromLeftSubTree(TreeNode r)
        {
            if(r==null) return Integer.MIN_VALUE;
            //r is the root node of the left subtree
            //for max in bst always move toward right
            int x=maxFromLeftSubTree(r.right);
            return Math.max(x, r.val);
        }

        //lec_41
        //validate a BST
        //left and right are bst
        //left max< root < right min
        //for max, we can maintain a class
        //so that O(n square) na ho complexity
        class bstPair{
            boolean isBST=true;
            long min=Long.MAX_VALUE;
            long max=Long.MIN_VALUE;
            //we will take long because in constraint
            //min and max are already a part of the tree
        }

        public bstPair treeIsBST(TreeNode root)
        {
            if(root==null) return new bstPair();

            bstPair lt=treeIsBST(root.left);
            bstPair rt=treeIsBST(root.right);

            bstPair ct=new bstPair();

            ct.min=Math.min(root.val, Math.min(lt.min, rt.min));
            ct.max=Math.max(root.val, Math.max(lt.max, rt.max));

            ct.isBST = lt.isBST && rt.isBST && (root.val>lt.max && root.val<rt.min);
            return ct;
        }


        //balanced tree
        //left balance, right balance
        //self balance
        class balanceHeight{
            boolean isb=true;
            int ht =-1;
        }

        public balanceHeight isBalanced(TreeNode root)
        {
            if(root== null) return new balanceHeight();

            balanceHeight ct=new balanceHeight();

            balanceHeight lt=isBalanced(root.left);
            if(lt.isb==false){
                ct.isb=false;
                return ct;
            }

            balanceHeight rt=isBalanced(root.right);
            if(!rt.isb) {
                ct.isb=false;
                return ct;
            }

            ct.ht =Math.max(lt.ht, rt.ht) +1;

            ct.isb= (Math.abs(lt.ht - rt.ht)<=1);
            return ct;
        }
    }
}
