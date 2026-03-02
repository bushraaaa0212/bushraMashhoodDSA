package basics;

import java.util.*;

//input data:

//10
//true
//20
//true
//60
//false
//false
//false
//true
//50
//false
//true
//40
//false
//false

public class Binary_Tree
{
    class Node{
        int val;
        Node leftChild;
        Node rightChild;
    }

    private Node root;

    Scanner ss=new Scanner(System.in);

    //constructor: jaise hi class ka object banega
    //a tree will be created
    public Binary_Tree(){
        System.out.println("to create a new BT: enter data, T/F, T/F");
        root= creatTree();
    }

    private Node creatTree()
    {
        //tree ko create kardo
        //and return the address of the root node
        int item=ss.nextInt();
        Node nn=new Node();
        nn.val=item;
        boolean hasLeftChild=ss.nextBoolean();
        if(hasLeftChild){
            nn.leftChild= creatTree();
        }
        boolean hasRightChild=ss.nextBoolean();
        if(hasRightChild){
            nn.rightChild=creatTree();
        }
        return nn;
    }


    //because root is private
    //we use encapsulation
    //this method is to display the tree in a way
    // in which it can be visualised
    public void display(){
        display(root);
        System.out.println();
        preorder(root);
        System.out.println();
        postorder(root);
        System.out.println();
        inorder(root);
        System.out.println();
        levelorder(root);
        System.out.println();
        AlignedLevelOrder();
    }
    private void display(Node nn)
    {
        if(nn==null) return;
        String s="<--"+nn.val+"-->";
        if(nn.leftChild!=null){
            s=nn.leftChild.val+s;
        }
        else{
            s="."+s;
        }
        if(nn.rightChild!=null){
            s=s+nn.rightChild.val;
        }
        else{
            s=s+".";
        }
        System.out.println(s);
        display(nn.leftChild);
        display(nn.rightChild);
    }


    //find out the max in a BT
    public int max()
    {
        return max(root);
    }
    private int max(Node nn)
    {
        if(nn==null) return Integer.MIN_VALUE;
        int LeftMax=max(nn.leftChild);
        int rightMax=max(nn.rightChild);
        return Math.max(nn.val, Math.max(LeftMax, rightMax));
    }

    //to search for a data in the Binary tree
    public boolean search(int item)
    {
        return search(root, item);
    }
    private boolean search(Node nn, int item)
    {
        if(nn==null) return false;
        if(nn.val==item) return true;
        if(search(nn.leftChild, item)) return true;
        return search(nn.rightChild, item);
    }


    //to calculate the height of the tree
    public int height(){
        return height(root);
    }
    private int height(Node nn){
        if(nn==null) return 0;
        //returning 0 here means
        //ht of single node is 1
        //if we want to take ht of single node as 0, return -1 in base case
        //this is so because we add 1 and return in answer
        int letHt=height(nn.leftChild);
        int rightHt=height(nn.rightChild);
        return Math.max(letHt, rightHt)+1;
    }

    //travel of trees:
    //1. pre-order: root left right
    //2. post-order: left right root
    //3. in-order: left root right
    //4, level-order: one level at a time

    private void preorder(Node nn){
        if(nn==null) return;
        System.out.print(nn.val+" ");
        preorder(nn.leftChild);
        preorder(nn.rightChild);
    }

    private void postorder(Node nn){
        if(nn==null) return;
        postorder(nn.leftChild);
        postorder(nn.rightChild);
        System.out.print(nn.val+" ");
    }

    private void inorder(Node nn){
        if(nn==null) return;
        inorder(nn.leftChild);
        System.out.print(nn.val+" ");
        inorder(nn.rightChild);
    }

    //for level order traversal we need a queue
    public void levelorder(Node nn)
    {
        //waise there is no need to pass node
        //because traversal always starts from root
        //but what if root is null

        if(nn==null) return;
        //queue is an interface in java
        Queue<Node> q=new LinkedList<>();
        q.add(nn);
        while(!q.isEmpty()){
            Node n=q.poll();
            System.out.print(n.val+" ");
            if(n.leftChild!=null) q.add(n.leftChild);
            if(n.rightChild!=null) q.add(n.rightChild);
        }
    }

    //every order should be printed in a different line
    public void AlignedLevelOrder()
    {
        Queue<Node> q=new LinkedList<>();
        int c=1, k=1;
        q.add(root);
        while(!q.isEmpty()){
            c=k;
            k=0;
            for(int i=0; i<c; i++)
            {
                Node n=q.poll();
                System.out.print(n.val+" ");
                if(n.leftChild!=null){
                    q.add(n.leftChild);
                    k++;
                }
                if(n.rightChild!=null){
                    q.add(n.rightChild);
                    k++;
                }
            }
            System.out.println();
        }
    }

}
