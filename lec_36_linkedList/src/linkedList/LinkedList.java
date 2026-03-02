package linkedList;

//implementation of LinkedList
//a class in java
//to implement this we need a non-primitive data type: class

public class LinkedList
{
    //if node was private: the scope of private inner class: only till the outer class
    //not even the subclasses of the outer class
    class Node{
        int val;
        Node next; //yaha par koi object creation nahi hua hai
        //that is only through "new" keyword
        //here, only a reference variable has been declared
        //since it has not been initialised, default null address has been stored
    }

    private Node head;
    private Node tail;
    //in leetCode questions, tail banaya hoga par access nhi diya hoga
    //sirf head se solve karna hoga question

    private int size;

    //TC=O(1)
    public void AddFirst(int item)
    {
        Node nn=new Node();
        nn.val=item;
        if(size==0){
            head=tail=nn;
        }
        else{
            nn.next=head;
            head=nn;
        }
        size++;
    }

    //TC=O(n)
    public void display()
    {
        //jis object ne call kiya
        //uske head se print hone start kardo
        Node temp=head; //if we traversed with the help of head
        //we would have lost the address to the previous nodes

        System.out.println();
        while(temp!=null){
            System.out.print(temp.val+"-->");
            temp=temp.next;
        }
        System.out.println(".");
       // System.out.println(GetNode(2));

    }

    //TC=O(1)
    public void AddLast(int item)
    {

        if(size==0){
            AddFirst(item);
        }
        else{
            Node nn=new Node();
            nn.val=item;
            tail.next=nn;
            tail=nn;
            size++;
        }
    }

    //this function will be used inside the LinkedList class itself
    //TC=O(n)
    private Node GetNode(int k)
    {
        Node temp=head;
        for(int i=0; i<k; i++)
        {
            temp=temp.next;
        }

        return temp;
    }

    //TC=O(n)
    public void AddAtIndex(int item, int k)throws Exception
    {
        if(k>size || k<0) throw new Exception("Linked List Index OutOfBounds");
        if(k==0) AddFirst(item);
        else if(k==size) AddLast(item);
        else{
            Node nn=new Node();
            nn.val=item;
            //prev node ka index lekr aao
            Node prev=GetNode(k-1);
            //always visualise and then solve LinkedList question
            nn.next=prev.next;
            prev.next=nn;
        }

    }

    //TC=O(1)
    public int getFirst()
    {
        return head.val;
    }

    //TC=O(1)
    public int getLast(){
        return tail.val;
    }

    //TC=O(n)
    public int getAtIndex(int k){
        return GetNode(k).val;
    }

    public int RemoveFirst()throws Exception
    {
        if(size==0) throw new Exception("Empty linkedList");
        Node temp=head;
        if(size==1){
            head=temp=null;
        }
        else{
            head=head.next;
            temp.next=null;
        }
        size--;
        return temp.val;
    }


    //TC=O(n)
    public int RemoveLast()throws Exception
    {
        if(size==0) throw new Exception("Empty linkedList");
        Node temp=tail;
        if(size==1) return RemoveFirst();
        else{
            tail=GetNode(size-2);
            tail.next=null;
            size--;
        }
        return temp.val;
    }


    //TC=O(n)
    public int RemoveAtIndex(int k) throws Exception
    {
        if(k<0 || k>=size) throw new Exception("LinkedList index OutOfBounds");
        if(k==0) return RemoveFirst();
        if(k==size-1) return RemoveLast();
        Node prev=GetNode(k-1);
        int val=(prev.next).val;
        prev.next=(prev.next).next;
        size--;
        return val;
    }

    //TC=O(1)
    public int GetSize(){
        return size;
    }


}
