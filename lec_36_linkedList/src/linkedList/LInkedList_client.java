package linkedList;

public class LInkedList_client
{
    public static void main(String[] args) throws Exception
    {
        LinkedList ll=new LinkedList();
        ll.AddFirst(10);
        ll.AddFirst(20);
        ll.AddFirst(7);
        ll.display();

        ll.AddFirst(30);
        ll.AddFirst(40);
        ll.AddFirst(50);
        ll.display();


        ll.AddLast(60);
        ll.AddLast(70);
        ll.AddLast(80);
        ll.AddLast(90);
        ll.AddLast(100);
        ll.display();

        System.out.println(ll.RemoveAtIndex(2));

        ll.display();



    }
}
