package lec_40_binarySearchTree;

public class BST_client
{
    public static void main(String[] args) {
        int[] in={10, 20, 30, 40, 50, 60, 70, 80, 90};

        BinarySearchTree bst=new BinarySearchTree(in);
        bst.display();
    }
}
