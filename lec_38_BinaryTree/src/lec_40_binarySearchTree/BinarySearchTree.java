package lec_40_binarySearchTree;

import basics.Binary_Tree;

public class BinarySearchTree
{
    class Node{
        int val;
        Node left;
        Node right;
    }
    private Node root;
    public BinarySearchTree(int[] in)
    {
        root=createTree(in, 0, in.length-1);
    }

    private Node createTree(int[] in, int si, int ei)
    {
        if(si>ei) return null;
        int mid=(si+ei)/2;
        Node nn=new Node();
        nn.val=in[mid];
        nn.left=createTree(in, si, mid-1);
        nn.right=createTree(in, mid+1, ei);
        return nn;
    }

    public void display()
    {
      display(root);
    }
    private void display(Node nn)
    {
        if(nn==null) return;
        String s="<--"+nn.val+"-->";
        if(nn.left!=null){
            s=nn.left.val+s;
        }
        else{
            s="."+s;
        }
        if(nn.right!=null){
            s=s+nn.right.val;
        }
        else{
            s=s+".";
        }
        System.out.println(s);
        display(nn.left);
        display(nn.right);
    }

}
