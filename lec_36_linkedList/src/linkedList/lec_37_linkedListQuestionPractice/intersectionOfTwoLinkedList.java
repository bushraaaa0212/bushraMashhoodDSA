package linkedList.lec_37_linkedListQuestionPractice;

public class intersectionOfTwoLinkedList
{
    public class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public class Solution {
        public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
            ListNode ta=headA, tb=headB;
            //TC=O(n)
            while(ta!=tb)
            {
                if(tb==null) tb=headA;
                else{
                    tb=tb.next;
                }

                if(ta==null) ta=headB;
                else{
                    ta=ta.next;
                }
            }
            return ta;
            //length nikaal kar bhi wohi TC aayegi
            //just that code kam likhna padega
            //udhar time bachega
        }
    }

}
