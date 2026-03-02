package linkedList.lec_37_linkedListQuestionPractice;

import linkedList.LeetCode.MiddleOfTheLinkedList;

import java.util.List;

public class reverseALinkedList
{
    public class ListNode {
          int val;
          ListNode next;
          ListNode() {}
          ListNode(int val) { this.val = val; }
          ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    //can also be done using recursion
    //TC=O(n)
    class Solution {

        public boolean isPalindrome(ListNode head)
        {
            ListNode mid=middleNode(head);
            ListNode head2=reverseList(mid);
            ListNode temp=head;
            while(head2!=null)
            {
                if(temp.val!=head2.val) return false;
                temp=temp.next;
                head2=head2.next;
            }
            return true;
        }


        public static ListNode reverseList(ListNode head)
        {
            ListNode prev=null;
            ListNode curr=head;
            while(curr!=null){
                ListNode nextNode=curr.next;
                curr.next=prev;
                prev=curr;
                curr=nextNode;
            }
            return prev;
        }

        public static ListNode middleNode(ListNode head)
        {

            ListNode s=head;
            ListNode f=head;
            while(f!=null && f.next!=null){
                s=s.next;
                f=f.next.next;
            }
            return s;
        }

    }

}
