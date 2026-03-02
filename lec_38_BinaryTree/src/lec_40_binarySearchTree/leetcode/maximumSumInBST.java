package lec_40_binarySearchTree.leetcode;

public class maximumSumInBST
{
    public class TreeNode
    {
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

    class Solution
    {
        class bstPair{
            boolean isBST=true;
            long min=Long.MAX_VALUE;
            long max=Long.MIN_VALUE;
            //we will take long because in constraint
            //min and max are already a part of the tree
            int sum=0; //left sum+ rigth sum+ root.val
            int ans =0;  //the max sum of BST
            //because even negative values exist
        }

        public bstPair treeIsBST(TreeNode root)
        {
            if(root==null) return new bstPair();

           bstPair lt=treeIsBST(root.left);
           bstPair rt=treeIsBST(root.right);

           bstPair ct=new bstPair();

            ct.min=Math.min(root.val, Math.min(lt.min, rt.min));
            ct.max=Math.max(root.val, Math.max(lt.max, rt.max));

            ct.sum = root.val+lt.sum+rt.sum; //sum of complete tree

            ct.isBST = lt.isBST && rt.isBST && (root.val>lt.max && root.val<rt.min);

            //updating the maximum sum of BST
            if(ct.isBST){
                ct.ans=Math.max(ct.sum, Math.max(lt.ans,rt.ans ));
            }
            else{
                //agar tree BST nahi hai, to us tree ka sum include nahi hoga in calculating answer
                ct.ans=Math.max(lt.ans,rt.ans);
            }
            return ct;
        }

        int camera=0;
        //minimum camera
        //0 means covered, 1 means has a camera on it, -1 means needs a camera of its own
        public int minCamera(TreeNode root)
        {
           if(root==null) return 0; //for the external nodes
           int lStatus= minCamera(root.left);
           int rStatus= minCamera(root.right);

           //if right or left child or both require a camera to cover them
            if(lStatus==-1 || rStatus==-1)
            {
                camera++;
                return 1; //the parent will have a camera to provide for its child
            }

            else if(lStatus==1 || rStatus==1)
            {
                //any of the children have the camera
                //given that none need a camera
                return 0; //the parent is covered
            }
            else{
                //both the children are covered,
                //they neither need a camera nor have a camera
                //the parent would require a camera to cover it
                return -1;
            }
        }

        //construct binary tree from inorder and preorder traversal

        public TreeNode buildingTree(int[] pre, int[] in, int plo, int phi, int ilo, int ihi)
        {
            if(plo>phi || ilo>ihi) return null;
            TreeNode nn=new TreeNode(pre[plo]);
            int idx=search(in, ilo, ihi, pre[plo]);
            int count=idx-ilo;
            nn.left=buildingTree(pre, in, plo+1, plo+count, ilo, idx-1);
            nn.right=buildingTree(pre, in, plo+count+1, phi, idx+1, ihi);
            return nn;
        }

        public int search(int[] in, int ilo, int ihi, int item)
        {
            for (int i = ilo; i <= ihi; i++)
            {
                if(item==in[i]) return i;
            }
            return 0;
        }





    }
}
