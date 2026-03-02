package linkedList.lec_37_linkedListQuestionPractice;

import linkedList.LeetCode.MiddleOfTheLinkedList;

public class sortList
{

    public class ListNode {
      int val;
      ListNode next;
      ListNode()
      {}
      ListNode(int val) {
          this.val = val;
      }
      ListNode(int val, ListNode next)
      {
          this.val = val;
          this.next = next;
      }
  }

    class Solution {
        public ListNode sortList(ListNode head)
        {
            if(head==null || head.next==null) return head;
            //merge Sort
            //1. divide the Linked List into two
            //onr head is head
            //the second head is mid.next
            ListNode mid=middleNode(head);
            ListNode headb=mid.next;
            mid.next=null;

            ListNode a=sortList(head);
            ListNode b=sortList(headb);

            return mergeTwoLists(a, b);

        }

        //we will solve this using merge Sort
        //mid nikaalne ke liye fast slow approach use hogi
        public ListNode middleNode(ListNode head)
        {
            ListNode s=head;
            ListNode f=head;
            while(f.next!=null && f.next.next!=null){
                s=s.next;
                f=f.next.next;
            }
            return s;
        }

        public ListNode mergeTwoLists(ListNode list1, ListNode list2)
        {
            ListNode dummy= new ListNode();
            ListNode temp=dummy;

            //we are not making new nodes
            //just 1 new node that has node.next--> head of the merged linked list
            //and then link the existing nodes in such a way that they are sorted in this link
            //that we are created

            ListNode i=list1, j=list2;
            while(i!=null && j!=null){
                if(i.val<j.val){
                    dummy.next=i;
                    dummy=dummy.next;
                    i=i.next;
                }
                else{
                    dummy.next=j;
                    dummy=dummy.next;
                    j=j.next;
                }
            }

            if(i!=null){
                dummy.next=i;
            }

            if(j!=null){
                dummy.next=j;
            }
            return temp.next;
        }
    }
}
