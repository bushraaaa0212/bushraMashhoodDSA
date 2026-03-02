package linkedList.lec_37_linkedListQuestionPractice;

public class mergeTwoSortedLinkedList
{
    public class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    class Solution {
        public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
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
