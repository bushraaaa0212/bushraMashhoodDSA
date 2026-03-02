package linkedList.LeetCode;

//Floydd cycle detection algorithm
public class LinkedListCycle
{
    class ListNode {
      int val;
      ListNode next;
      ListNode(int x) {
          val = x;
          next = null;
      }
  }

    public class Solution
    {
        public boolean hasCycle(ListNode head)
        {
            //concept of relative motion
            ListNode s=head;
            ListNode f=head;
            while(f!=null && f.next!=null){
                s=s.next;
                f=f.next.next;
                if(s==f) return true;
            }
            return false;
        }
    }
}
